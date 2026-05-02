package com.SalambekMagamadov.TestLesson.domain.repo;

import com.SalambekMagamadov.TestLesson.domain.model.IMenuItem;
import com.SalambekMagamadov.TestLesson.domain.model.MenuItem;
import com.SalambekMagamadov.TestLesson.domain.model.MenuSection;
import java.util.List;

public interface MenuItemRepo {
    IMenuItem saveMenuItem(IMenuItem menuItem);
    IMenuItem updateMenuItem(IMenuItem menuItem);
    IMenuItem getMenuItemById(Long id);
    List<IMenuItem> getMenuItemsBySection(MenuSection section);
    void deleteMenuItem(IMenuItem menuItem);

}
