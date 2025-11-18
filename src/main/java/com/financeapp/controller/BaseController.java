package com.financeapp.controller;

import com.financeapp.service.NavigationService;

/**
 * Interface para que o NavigationService possa injetar a si mesmo
 * nos controladores que precisam de navegação.
 */
public interface BaseController {
    void initService(NavigationService navigationService);
}