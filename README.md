# 2307 Bank App – Project 26

## Project Overview

The 2307 Bank App is a simple banking application built with Java. Customers can easily manage their accounts, deposit and withdraw money, transfer funds, and check their balances. Bank administrators can also manage customers and their accounts.

## Team Members

- Jenny
- Eli
- Willow

## Iteration 1 User Stories

1. A bank customer should be able to withdraw money from an existing bank account.
2. A bank customer should be able to check the balance of an existing bank account.
3. A bank customer should be able to view their transaction history for an account.
4. A bank customer should be able to create an additional bank account.
5. A bank customer should be able to close an existing bank account.
6. A bank administrator should be able to collect fees from existing bank accounts when necessary.

## Iteration 2 User Stories

1. Multiple bank customers should be able to create individual user accounts.
2. A bank administrator should be able to promote other users to administrators.
3. A bank customer should be able to add authorized users to their bank accounts.
4. A bank customer should be able to view a list of all their active bank accounts.
5. A bank customer should be able to select a bank account from their active bank accounts.
6. A bank customer should be able to transfer money between their existing bank accounts.
7. A bank customer should be able to rename any of their existing bank accounts.
8. A bank customer should be able to view their combined balance across all their bank accounts.

## What user stories do you intend to complete next iteration?

1. A bank customer should be able to set a savings goal for an existing bank account.
2. A bank customer should be able to set a daily withdrawal limit for an account.
3. A bank customer should be able to filter their transaction history by transaction type.
4. A bank customer should be able to view the total amount deposited into an existing bank account.
5. A bank customer should be able to view the total amount withdrawn from an existing bank account.
6. A bank administrator should be able to freeze an existing bank account.
7. A bank administrator should be able to unfreeze a frozen bank account.

## Is there anything that you implemented but doesn't currently work?

Based on our testing so far, the total account balance, account renaming, and money transfer features are functioning as expected. These three features were successfully verified through manual testing and 15 passing JUnit tests.

A minor area for improvement is handling unexpected user input in some menu options. We plan to improve input validation in future iterations to provide a smoother and more user-friendly experience.

## What commands are needed to compile and run your code from the command line?

The application includes a shell script that automatically compiles and runs the program.

From the root directory of the repository, execute:

`./runApp.sh`

If execution permission is required, run:

`chmod +x runApp.sh`

Then execute the script again.
