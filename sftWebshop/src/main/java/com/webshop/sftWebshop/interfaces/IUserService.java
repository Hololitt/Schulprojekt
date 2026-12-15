package com.webshop.sftWebshop.interfaces;

import com.webshop.sftWebshop.DTOs.UserSearchResponse;
import com.webshop.sftWebshop.models.User;

import java.util.Optional;

public interface IUserService {
    UserSearchResponse findUserByUserId(Integer userId);
    Optional<User> findUserByEmail(String email);
}
