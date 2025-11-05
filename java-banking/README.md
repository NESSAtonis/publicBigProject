# Global Trust Bank - Banking System (Java)

A comprehensive enterprise-grade banking system built with Java, featuring complete account management, transaction processing, loan services, card management, and security features.

## Features

### Core Banking
- **Multiple Account Types**: Checking, Savings, Business, Investment, Credit
- **Customer Management**: Registration, KYC verification, credit scores
- **Transaction Processing**: Deposits, withdrawals, transfers with audit trails
- **Loan Services**: Personal, home, auto, business, student loans
- **Card Management**: Debit, credit, prepaid, virtual cards

### Security
- Authentication & session management
- Fraud detection system
- Security audit logging
- Encryption utilities

### Reporting
- Account summaries
- Customer reports
- Transaction reports
- Account statements

### Notifications
- Email notifications
- SMS alerts
- Transaction confirmations
- Low balance alerts

## Project Structure

```
src/main/java/com/banking/
├── models/          # 21 model classes and enums
├── dao/             # 5 DAO classes for data access
├── services/        # 6 service layer classes
├── controllers/     # 1 main controller
├── exceptions/      # 6 custom exception classes
├── utils/           # 4 utility classes
├── security/        # 3 security classes
├── reports/         # 2 report generators
├── notifications/   # 3 notification services
├── config/          # 1 configuration class
└── Main.java        # Application entry point
```

## File Count: 52+ Java files

### Models (21 files)
- Account (abstract), CheckingAccount, SavingsAccount, BusinessAccount
- Customer, CreditScore, CreditRating
- Transaction, Loan, Card
- Multiple enums: AccountType, AccountStatus, CustomerType, CustomerStatus, TransactionType, TransactionStatus, LoanType, LoanStatus, CardType, CardStatus

### DAOs (5 files)
- AccountDAO, CustomerDAO, TransactionDAO, LoanDAO, CardDAO

### Services (6 files)
- AccountService, CustomerService, TransactionService
- LoanService, CardService

### Other Components
- Controllers, Exceptions, Utils, Security, Reports, Notifications, Config

## How to Build and Run

### Prerequisites
```bash
Java JDK 11 or higher
```

### Compile
```bash
cd java-banking
javac -d bin -sourcepath src/main/java $(find src/main/java -name "*.java")
```

### Run
```bash
java -cp bin com.banking.Main
```

## Features Demonstrated

1. Customer registration with KYC
2. Multiple account creation
3. Deposit and withdrawal operations
4. Inter-account transfers
5. Card issuance
6. Loan applications
7. Comprehensive reporting
8. Security features

## Design Patterns

- **DAO Pattern**: Data access abstraction
- **Service Layer**: Business logic separation
- **MVC Pattern**: Clean architecture
- **Strategy Pattern**: Account types with polymorphism
- **Observer Pattern**: Notification system
- **Singleton Pattern**: Configuration

## Key Features

### Account Management
- Overdraft protection for checking accounts
- Minimum balance requirements for savings
- Transaction limits for business accounts
- Interest calculation for all account types

### Transaction Processing
- Atomic transactions with rollback
- Transaction reference numbers
- Fee calculation
- Transaction history

### Security
- Session-based authentication
- Fraud detection for large transactions
- Audit logging for all operations
- Encrypted sensitive data

### Loans
- Multiple loan types
- Monthly payment calculation
- Interest rate management
- Loan approval workflow

## Configuration

Edit `BankingConfig.java` to customize:
- Bank name and code
- Transaction limits
- Security settings
- Fee structures

## Future Enhancements

- Database persistence (JDBC/JPA)
- REST API with Spring Boot
- Web interface
- Mobile app integration
- Real-time fraud detection
- ATM simulation
- Check processing
- International transfers
- Investment portfolios
- Bill payment services

## License

Open source - Educational purposes
