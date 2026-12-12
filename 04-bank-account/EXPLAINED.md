# 04 - Bank Account

## What it does
It makes a bank account where you can deposit, withdraw and see the balance.
It stops wrong actions, such as withdrawing more money than you have.

## Real-life example
An ATM. You cannot open the machine and change your balance yourself.
You can only use its buttons, and it says no if you ask for too much money.

## How to run
```
cd 04-bank-account
javac Main.java
java Main
```

Expected output:
```
Account owner: Asha
After deposit of 1000: 1000.0
After withdraw of 300: 700.0
Withdraw of 5000 failed: Not enough balance
Deposit of -50 failed: Amount must be more than zero
Final balance: 700.0
```

## Block-by-block explanation
1. **`private double balance`**: other classes cannot write `account.balance = 999999`.
   This is encapsulation.
2. **Constructor**: saves the owner name and starts the balance at 0.
3. **`getOwner` and `getBalance`**: allow reading only. There is no `setBalance` on purpose.
4. **`deposit`**: refuses zero or negative amounts, then adds the money.
5. **`withdraw`**: refuses zero or negative amounts, and any amount bigger than the balance.
   The check happens before the money is taken, so a failed withdraw changes nothing.
6. **`throw new IllegalArgumentException(...)`**: stops the method and reports the problem.
7. **`try` and `catch`**: we try the risky action. If it fails, `catch` prints the reason
   and the program continues.

Note: `double` keeps this example simple. Real banking code uses `BigDecimal`,
because `double` can have tiny rounding errors.

## Interview questions
**1. What is encapsulation, and where is it used here?**
Keeping data and its methods together in one class, and hiding the data from outside.
Here `balance` is private and changes only through `deposit` and `withdraw`, which check the rules.

**2. What is the difference between `throw` and `throws`?**
`throw` actually raises an exception inside a method. `throws` is written in the
method's first line to warn callers that it may raise an exception.

**3. Is `IllegalArgumentException` checked or unchecked?**
Unchecked, because it extends `RuntimeException`. Java does not force us to catch it.
Checked exceptions, like `IOException`, must be caught or declared with `throws`.
