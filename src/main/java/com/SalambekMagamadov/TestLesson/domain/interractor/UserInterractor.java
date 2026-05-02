package com.SalambekMagamadov.TestLesson.domain.interractor;

import com.SalambekMagamadov.TestLesson.domain.model.IUser;
import com.SalambekMagamadov.TestLesson.domain.model.User;
import com.SalambekMagamadov.TestLesson.domain.repo.UserRepo;
import lombok.Setter;

@Setter
public class UserInterractor {

    private final UserRepo repo;

    public UserInterractor(UserRepo userRepo) {
        this.repo = userRepo;
    }

    public IUser createUser(IUser user){
        return repo.saveUser(user);
    }

    public void deleteUser(IUser user){
        repo.deleteUser(user);
    }

    public IUser getUserByEmail(String email){
        return repo.getUserByEmail(email);
    }

    public IUser updateUser(IUser user) {
        return repo.updateUser(user);
    }

}