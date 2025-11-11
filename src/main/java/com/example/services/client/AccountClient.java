package com.example.services.client;

import com.example.services.model.Account;
import com.example.services.service.AccountService;

/*
 * NON-FUNCTIONAL: this is an example implementation. This would be used to set up accounts in a specific state
 * if required by a test case. This avoids doing it through the UI making execution more efficient.
 */
public class AccountClient implements AccountService {

  @Override
  public Account createAccount(String username, String password) {
    return null;
  }

  @Override
  public Account updateAccountStatus(String username, String password) {
    return null;
  }

  @Override
  public Account getAccount(String accountId) {
    return null;
  }

  @Override
  public Account deleteAccount(String accountId) {
    return null;
  }
}
