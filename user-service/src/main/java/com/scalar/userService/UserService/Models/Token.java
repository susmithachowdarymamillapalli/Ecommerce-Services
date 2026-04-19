package com.scalar.userService.UserService.Models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Entity
@Getter
@Setter
public class Token extends BaseModel {
    @Column(unique = true, nullable = false)
    private String value;

    @ManyToOne
    private User user;

    private Date expiryAt;
}
