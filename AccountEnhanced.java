/**
 * AccountEnhanced.java
 *
 * A pure entity class representing a bank account with:
 *  - Age validation
 *  - Account type validation
 *  - Minimum balance rules (on creation and on withdrawal)
 *  - Account status management (Active / Inactive)
 *  - PIN protection for withdrawals
 *
 * Design notes:
 *  - The constructor "self-corrects" invalid input instead of throwing
 *    exceptions, so an Account object is ALWAYS left in a valid state.
 *  - Every risky operation (deposit, withdraw, closeAccount, reopenAccount,
 *    setPin) returns a boolean instead of throwing, so calling code can
 *    check success/failure with a simple if-statement.
 *  - No System.out / display logic lives here — this class only holds
 *    data and enforces rules on that data.
 */
public class AccountEnhanced {

  // ---------- Fields ----------
  private int accountNumber;
  private String name;
  private int age;
  private double balance;
  private String accountType;   // "Savings" or "Current"
  private String status;        // "Active" or "Inactive"
  private Integer pin;          // boxed so it can be null (no PIN set yet)

  // ---------- Constructor ----------
  public AccountEnhanced(int accountNumber, String name, int age,
                          double initialBalance, String accountType) {

      this.accountNumber = accountNumber;
      this.name = name;

      // Enhancement 1: Age Validation
      this.age = (age < 18) ? 18 : age;

      // Enhancement 2: Account Type Validation
      if (accountType == null ||
          !(accountType.equals("Savings") || accountType.equals("Current"))) {
          this.accountType = "Savings";
      } else {
          this.accountType = accountType;
      }

      // Enhancement 3: Minimum Balance Rules on Creation
      double minimumBalance = getMinimumBalance();
      this.balance = (initialBalance < minimumBalance) ? minimumBalance : initialBalance;

      // New accounts start Active with no PIN set
      this.status = "Active";
      this.pin = null;
  }

  // ---------- Helper: minimum balance based on account type ----------
  private double getMinimumBalance() {
      return this.accountType.equals("Current") ? 1000.0 : 500.0;
  }

  // ---------- deposit (with status check) ----------
  public boolean deposit(double amount) {
      if (!status.equals("Active")) {
          return false; // Enhancement 5: inactive accounts can't transact
      }
      if (amount <= 0) {
          return false; // basic sanity check
      }
      balance += amount;
      return true;
  }

  // ---------- withdraw (with PIN + minimum balance check) ----------
  public boolean withdraw(double amount, int pin) {
      // 1. Account must be active
      if (!status.equals("Active")) {
          return false;
      }
      // 2. Amount must be positive
      if (amount <= 0) {
          return false;
      }
      // 3. PIN must be set and must match
      if (!verifyPin(pin)) {
          return false;
      }
      // 4. Minimum balance enforcement
      double minimumBalance = getMinimumBalance();
      if (balance - amount < minimumBalance) {
          return false;
      }
      balance -= amount;
      return true;
  }

  // ---------- Enhancement 5: Account Status Management ----------
  public boolean closeAccount() {
      if (status.equals("Inactive")) {
          return false; // already closed
      }
      status = "Inactive";
      return true;
  }

  public boolean reopenAccount() {
      if (status.equals("Active")) {
          return false; // already active
      }
      status = "Active";
      return true;
  }

  // ---------- Enhancement 6: PIN Protection ----------
  public boolean setPin(int pin) {
      if (pin < 1000 || pin > 9999) {
          return false; // must be exactly 4 digits
      }
      this.pin = pin;
      return true;
  }

  public boolean verifyPin(int pin) {
      if (!hasPin()) {
          return false; // no PIN set yet — nothing to verify against
      }
      return this.pin == pin;
  }

  public boolean hasPin() {
      return pin != null;
  }

  // ---------- Basic getters (entity class — no display/print logic) ----------
  public int getAccountNumber() { return accountNumber; }
  public String getName() { return name; }
  public int getAge() { return age; }
  public double getBalance() { return balance; }
  public String getAccountType() { return accountType; }
  public String getStatus() { return status; }
}