package com.SalambekMagamadov.TestLesson.presentation.service;

import com.SalambekMagamadov.TestLesson.domain.interractor.UserInterractor;
import com.SalambekMagamadov.TestLesson.domain.repo.UserRepo;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class UserService extends UserInterractor {

    private UserRepo userRepo;

    public UserService(@Qualifier("URwAL") UserRepo userRepo) {
        super(userRepo);
    }

}