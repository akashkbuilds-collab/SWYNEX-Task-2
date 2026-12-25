# Inventory Stock Movement System

## Overview
A Java-based inventory management system developed for SWYNEX Internship Task 2. It processes inbound and outbound stock movements across multiple warehouses.

## Features
- Load opening stock from CSV.
- Process inbound and outbound movements.
- Reject invalid quantities and directions.
- Prevent insufficient stock transactions.
- Display updated inventory balances.

## Technologies Used
- Java
- HashMap
- CSV file handling
- VS Code

## Execution

Compile:
`javac src/*.java`

Run:
`java -cp src Main`

## Validation Results

| Test Case | Result |
|---|---|
| Inbound movement | Passed |
| Outbound movement | Passed |
| Invalid direction | Passed |
| Insufficient stock | Passed |

## Results
- 24 stock movements processed.
- 16 SKU–warehouse combinations maintained.
- All four executed validation tests passed.

## Author
Akash K.

## Assumptions
- Opening stock is provided through a CSV file.
- Movement quantities are positive integers.
- Stock is maintained separately for each warehouse and SKU.

## Limitations
- No database integration.
- No graphical user interface.
- Inventory is stored in memory.
- Malformed CSV records are not fully handled.
- Duplicate movement detection is not implemented.