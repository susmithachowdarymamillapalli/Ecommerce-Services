package com.scalar.userService.UserService.Services;

import com.scalar.userService.UserService.Exceptions.InvalidCredentialsException;
import com.scalar.userService.UserService.Exceptions.InvalidTokenException;
import com.scalar.userService.UserService.Exceptions.UserAlreadyExistsException;
import com.scalar.userService.UserService.Models.Token;
import com.scalar.userService.UserService.Models.User;
import com.scalar.userService.UserService.Repositories.TokenRepository;
import com.scalar.userService.UserService.Repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.util.Base64;
import java.util.Calendar;
import java.util.Date;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {
    private UserRepository userRepository;
    private TokenRepository tokenRepository;
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    @Autowired
    public UserServiceImpl(UserRepository userRepository, BCryptPasswordEncoder bCryptPasswordEncoder, TokenRepository tokenRepository) {
        this.userRepository = userRepository;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
        this.tokenRepository = tokenRepository;
    }

    @Override
    public User signUp(String name, String email, String password) {
        Optional<User> userOptional = userRepository.findByEmail(email);
        if(userOptional.isPresent()){
            throw new UserAlreadyExistsException(email);
        }

        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setHashedPassword(bCryptPasswordEncoder.encode(password));

        return userRepository.save(user);
    }

    @Override
    public Token login(String email, String password) {
        Optional<User> userOptional = userRepository.findByEmail(email);

        if(userOptional.isEmpty()){
            throw new InvalidCredentialsException();
        }

        User user = userOptional.get();
        if(!bCryptPasswordEncoder.matches(password, user.getHashedPassword())){
            throw new InvalidCredentialsException();
        }

        Token token = createToken(user);
        return tokenRepository.save(token);
    }

    @Override
    public User validate(String token) {
        Optional<Token> tokenOptional = tokenRepository.findByValueAndDeletedAndExpiryAtGreaterThan(
          token, false, new Date());

        if(tokenOptional.isEmpty()){
            throw new InvalidTokenException();
        }

        Token token1 = tokenOptional.get();
        return token1.getUser();
    }

    @Override
    public void logout(String token) {
        Optional<Token> optionalToken = tokenRepository.findByValueAndDeleted(
                token, false
        );

        if(optionalToken.isEmpty()){
            throw new InvalidTokenException();
        }

        Token token1 = optionalToken.get();
        token1.setDeleted(true);
        tokenRepository.save(token1);
    }

    private static final SecureRandom SECURE_RANDOM = new SecureRandom();

    private Token createToken(User user){
        Token token = new Token();
        token.setUser(user);
        byte[] randomBytes = new byte[96];
        SECURE_RANDOM.nextBytes(randomBytes);
        token.setValue(Base64.getUrlEncoder().withoutPadding().encodeToString(randomBytes));

        Date today = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(today);
        calendar.add(Calendar.DAY_OF_MONTH, 30);
        Date dateAfter30Days = calendar.getTime();

        token.setExpiryAt(dateAfter30Days);
        token.setDeleted(false);

        return token;
    }
}
