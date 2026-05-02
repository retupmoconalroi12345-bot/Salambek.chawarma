package com.SalambekMagamadov.TestLesson.domain.repo;

import com.SalambekMagamadov.TestLesson.domain.model.IUser;
import com.SalambekMagamadov.TestLesson.domain.model.User;
import lombok.Data;


public interface UserRepo {
    IUser saveUser(IUser user);
    void deleteUser(IUser user);
    IUser getUserByEmail(String email);
    IUser updateUser(IUser user);
}
