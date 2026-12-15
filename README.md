# project26

## Team Members:

* Jenny
* Eli
* Willow


## User stories

### Iteration 1 User Stories

1. A bank customer should be able to withdraw money from an existing bank account.
2. A bank customer should be able to check the balance of an existing bank account.
3. A bank customer should be able to view their transaction history for an account.
4. A bank customer should be able to create an additional bank account.
5. A bank customer should be able to close an existing bank account.
6. A bank administrator should be able to collect fees from existing bank accounts when necessary.

### Iteration 2 User Stories

1. Multiple bank customers should be able to create individual user accounts.
2. A bank administrator should be able to promote other users to administrators.
3. A bank customer should be able to view a list of all their active bank accounts.
4. A bank customer should be able to transfer money between their existing bank accounts.
5. A bank customer should be able to rename any of their existing bank accounts.
6. A bank customer should be able to view their total balance across all their bank accounts.


### What user stories were completed this iteration? (Iteration 3)

1. An admin should be able to add time based fees to users with attached fee reasoning that shows in transaction history.
2. A bank customer should be able to take out a loan with time based interest fees.
3. A bank administrator should be able to view all user accounts and their respective bank accounts list.
4. A bank customer should be able to create joint bank accounts shared with another customer of the app.
5. A bank customer should be able to log in to, log out of, and create password protected accounts from a dedicated login menu
6. A bank customer should be able to change their password by verifying their current password.
7. A bank administrator should be able to freeze/unfreeze an existing bank account.
8. A bank customer should be able to set a daily withdrawal limit for an account.
9. A bank customer should be able to see which bank account is currently selected.
10. A bank customer should be able to filter their transaction history by transaction type, such as deposits, withdrawals, and transfers.


## Is there anything that you implemented but doesn't currently work?
Everything implemented works as expected.

## What commands are needed to compile and run your code from the command line?
The application includes a shell script that automatically compiles and runs the program.

From the root directory of the repository, execute:

`./runApp.sh`

If execution permission is required, run:

`chmod +x runApp.sh`

Then execute the script again.

To access the built-in account, select either "Login as user" or "Login as admin" and use the following default credentials:
- Username: root
- Password: root

The same credentials can be used to access both customer and administrator functionalities without creating a new account.
