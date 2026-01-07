package com.BankingApplication.controller;

import com.BankingApplication.service.AccountService;
import com.BankingApplication.dto.Accountdto;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private AccountService accountService;

    public AccountController(AccountService accountService){
        this.accountService = accountService;
    }

    @PostMapping
    public ResponseEntity<Accountdto> addaccount(@RequestBody Accountdto accoundto){
        return new ResponseEntity<>(accountService.createAccount(accoundto) , HttpStatus.CREATED);
    }

    //get Account REST API 

    @GetMapping("/{id}")
    public ResponseEntity<Accountdto> getAccountById(@PathVariable Long id ){
        Accountdto accountdto =  accountService.getAccountById(id);
   return ResponseEntity.ok(accountdto);

    }
 //Deposit ReSt api
@PutMapping("/{id}/deposit")
 public ResponseEntity<Accountdto> deposit(@PathVariable Long id ,
                                              @RequestBody Map<String , Double> request){

    Double amount = request.get("amount");                                       
       Accountdto accountdto = accountService.deposit(id,amount);

        return ResponseEntity.ok(accountdto);                                      }
            
 
//withdrwa rest api
@PutMapping("/{id}/withdraw")
public ResponseEntity<Accountdto> withdraw(@PathVariable Long id,
                                            @RequestBody Map<String,Double> request){

    double amount = request.get("amount");
    Accountdto accountdto = accountService.withdraw(id,amount);
    return ResponseEntity.ok(accountdto);
}

//get all accounts rest api
@GetMapping
public ResponseEntity<List<Accountdto>> getAllAccounts(){
    List<Accountdto> accounts = accountService.getAllAccounts();
    return ResponseEntity.ok(accounts);
}

//delete account rest api 
@DeleteMapping("/{id}")
public ResponseEntity<String> deleteAccount(@PathVariable Long id){
    accountService.deleteAccount(id);
    return ResponseEntity.ok("Account is deletd succesfully!");
}

}
