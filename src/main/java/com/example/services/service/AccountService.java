package com.example.services.service;

import com.example.services.model.Account;

public interface AccountService {

  Account createAccount(String username, String password);

  Account updateAccountStatus(String username, String password);

  Account getAccount(String accountId);

  Account deleteAccount(String accountId);
}
