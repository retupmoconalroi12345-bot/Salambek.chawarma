package com.SalambekMagamadov.TestLesson.presentation.service;

import com.SalambekMagamadov.TestLesson.domain.interractor.MenuItemInterractor;
import com.SalambekMagamadov.TestLesson.domain.repo.MenuItemRepo;
import org.springframework.stereotype.Service;

@Service
public class MenuItemService extends MenuItemInterractor {


    public MenuItemService(MenuItemRepo repo) {
        super(repo);
    }
}
