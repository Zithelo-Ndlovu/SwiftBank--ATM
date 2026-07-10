# SwiftBank- ATM
A Java Swing banking application with login authentication, account management, and JSON persistence.

## Features
- Secure login with SHA-256 password hashing
- Savings and Current account support
- Deposit and withdrawal transactions
- Transaction history with date and balance tracking
- Monthly interest application for savings accounts
- Overdraft support for current accounts
- JSON file persistence via Gson

## Project Structure
- `src/app` — Main entry point
- `src/model` — Account, Transaction, and utility classes
- `src/gui` — Swing frames for Login, ATM, and Transaction History

## Technologies
- Java (Swing for UI)
- Gson 2.10.1 (JSON persistence)
- SHA-256 (password hashing)

## Default Test Accounts
| Account Number | Name | Password |
| ACC001 | John Doe | password123 |
| ACC002 | Jane Smith | jane456 |
| ACC003 | Sipho Ndlovu | sipho789 |
| ACC004 | Thabo Mokoena | thabo321 |
| ACC005 | Ayanda Dlamini | ayanda654 |

## How to Run
1. Clone the repository
2. Add `gson-2.10.1.jar` to the `lib/` folder
3. Open in VS Code with the Java Extension Pack installed
4. Run `Main.java`
