package com.SalambekMagamadov.TestLesson.domain.interractor;

import com.SalambekMagamadov.TestLesson.domain.model.IMenuItem;
import com.SalambekMagamadov.TestLesson.domain.model.MenuItem;
import com.SalambekMagamadov.TestLesson.domain.model.MenuSection;
import com.SalambekMagamadov.TestLesson.domain.repo.MenuItemRepo;
import  java.util.List;

public class MenuItemInterractor {

    private final MenuItemRepo repo;

    public MenuItemInterractor(MenuItemRepo repo) {
        this.repo = repo;
    }

    public IMenuItem saveMenuItem(IMenuItem menuItem){
        return repo.saveMenuItem(menuItem);
    }

    public IMenuItem updateMenuItem(IMenuItem menuItem){
        return repo.updateMenuItem(menuItem);
    }

    public List<IMenuItem> getMenuItemsBySection(MenuSection section){
        return repo.getMenuItemsBySection(section);
    }

    public IMenuItem getMenuItemById(Long id){
        return repo.getMenuItemById(id);
    }

}
