package com.BankingApplication.service.impl;

import com.BankingApplication.mapper.AccountMapper;
import com.BankingApplication.dto.Accountdto;
import com.BankingApplication.entity.Account;
import com.BankingApplication.exception.accountException;
import com.BankingApplication.repository.AccountRepository;
import com.BankingApplication.service.AccountService;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;
import java.util.List;




@Service
public class AccountServiceimpl  implements AccountService {

    private AccountRepository  accountRepository;
    
    public AccountServiceimpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public Accountdto createAccount(Accountdto accountdto){
        Account account =AccountMapper.mapToAccount(accountdto);
        Account savedAccount = accountRepository.save(account);
        return AccountMapper.mapToAccountdto(savedAccount);
    }


    public Accountdto getAccountById(Long id){

       Account account = accountRepository
       .findById(id)
       .orElseThrow(() -> new accountException("Account does not exists"));

       return AccountMapper.mapToAccountdto(account);
    }

    @Override
    public Accountdto deposit(Long id, double amount){
        Account account = accountRepository
       .findById(id)
       .orElseThrow(() -> new accountException("Account does not exists"));
       
        double total = account.getBalance() +amount;
        account.setBalance(total);
        Account savedAccount = accountRepository.save(account);
    return AccountMapper.mapToAccountdto(savedAccount);
    }

    @Override
    public Accountdto withdraw(Long id, Double amount){

         Account account = accountRepository
       .findById(id)
       .orElseThrow(() -> new accountException("Account does not exists"));
       
        if(account.getBalance() < amount){
            throw new RuntimeException("Insufficient Balance");
        }


        double total = account.getBalance()- amount;
        account.setBalance(total);
        Account savedAccount = accountRepository.save(account);



        return AccountMapper.mapToAccountdto(savedAccount);
    }

      
    @Override
    public List<Accountdto> getAllAccounts(){
        List<Account> accounts = accountRepository.findAll();
        return accounts.stream().map((account)  -> AccountMapper.mapToAccountdto(account))
                .collect(Collectors.toList());
    }

    @Override
    public void deleteAccount(Long id) {
        Account account = accountRepository
       .findById(id)
       .orElseThrow(() -> new accountException("Account does not exits"));

       accountRepository.deleteById(id);
    
    }
}
