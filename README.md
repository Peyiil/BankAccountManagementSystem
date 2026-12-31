# BankAccountManagementSystem

## UML Class Diagram

```mermaid
classDiagram
    class BankAccount {
        -final String accountNumber
        -String ownerName
        -double balance
        -boolean active
        +BankAccount(accountNumber: String, ownerName: String, initialBalance: double)
        +getAccountNumber() String
        +getOwnerName() String
        +getBalance() double
        +isActive() boolean
        +setOwnerName(ownerName: String) void
        +deposit(amount: double) void
        +withdraw(amount: double) void
        +closeAccount() void
        -ensureActive() void
        +toString() String
    }

    class Main {
        +main(args: String[]) void
    }

    Main --> BankAccount : uses
```
