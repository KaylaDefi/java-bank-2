# Bank Balance App - Test Cases

## Test Case 1: Initial Balance Setup
1. Launch the application
2. Enter initial balance: $1000.00
3. Click "Set Initial Balance"
4. **Expected Result**: Balance displays $1,000.00, initial balance field becomes disabled

## Test Case 2: Valid Deposit
1. After setting initial balance to $1000.00
2. Enter amount: $250.50
3. Click "Deposit"
4. **Expected Result**: Balance shows $1,250.50, success message appears

## Test Case 3: Valid Withdrawal
1. Starting balance: $1,250.50
2. Enter amount: $100.00
3. Click "Withdraw"
4. **Expected Result**: Balance shows $1,150.50, success message appears

## Test Case 4: Insufficient Funds
1. Starting balance: $1,150.50
2. Enter amount: $2000.00
3. Click "Withdraw"
4. **Expected Result**: Error message about insufficient funds, balance unchanged

## Test Case 5: Invalid Input
1. Enter non-numeric value: "abc"
2. Try to deposit or withdraw
3. **Expected Result**: Error message about invalid amount format

## Test Case 6: Negative Initial Balance
1. Before setting initial balance, enter: -500
2. Click "Set Initial Balance"
3. **Expected Result**: Error message preventing negative initial balance

## Test Case 7: Exit Functionality
1. Perform several transactions
2. Click "Exit" button
3. **Expected Result**: Final balance dialog appears, then application closes

## Screenshots Needed:
- [ ] Initial application launch
- [ ] Setting initial balance
- [ ] Successful deposit
- [ ] Successful withdrawal
- [ ] Insufficient funds error
- [ ] Invalid input error
- [ ] Final balance on exit
