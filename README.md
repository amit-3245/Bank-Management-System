# Simple Bank Management System (Java, Console)

## Overview
A small, beginner-friendly console bank system in Java.
Features:
- Create account (auto-generated account number)
- View account details (PIN)
- Deposit, Withdraw (balance checked)
- Transfer between accounts
- Transaction history
- List all accounts
- Delete account (confirmation)
- Persistence: data stored in data/accounts.csv and data/transactions.csv

## Requirements
- Java 8 or newer (JDK installed)
- No external libraries

## Project structure
See folder structure:
src/*.java
data/*.csv

## Compile & Run
1. Make sure you are in project root (where `src/` is).
2. Create data folder:
   - Windows: `mkdir data`
   - Linux/macOS: `mkdir -p data`
3. Compile:
   `javac -d bin src/*.java`
4. Run:
   `java -cp bin Main`
5. Optional test harness:
   `java -cp bin TestHarness`

## CSV files
- data/accounts.csv: accountNumber|name|balance|pin|createdAt
- data/transactions.csv: timestamp|accountNumber|type|amount|balanceAfter|note

## How to extend
- Add password hashing instead of storing PIN.
- Use JSON instead of CSV.
- Add interest calculation and monthly reports.
- Add simple UI (Swing or JavaFX) when ready.

## Notes
- For safety, do not put commas `,` in names (app uses `|` separator).
- This app is for learning and demo only.
