package com.BankingApplication.mapper;

import com.BankingApplication.entity.Account;
import com.BankingApplication.dto.Accountdto;
public class AccountMapper {

    public static Account mapToAccount(Accountdto accountdto){

        Account account = new Account(
           accountdto.id(),
           accountdto.accountHolderName(),
           accountdto.balance()
        );
return account;
    }

   public static Accountdto mapToAccountdto(Account account){

    Accountdto  accountdto = new Accountdto(
        account.getId(),
        account.getAccountHolderName(),
        account.getBalance()
    );
  return accountdto;
   }


}
