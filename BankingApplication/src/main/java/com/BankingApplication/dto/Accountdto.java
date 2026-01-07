package com.BankingApplication.dto;

//import lombok.AllArgsConstructor;
//import lombok.Data;

//@Data
//@AllArgsConstructor
//public class Accountdto {
    //private long id;
   // private String accountHolderName;
    //private double balance;
//}

public record Accountdto(Long id, 
                         String accountHolderName,
                           double balance){

                           }
