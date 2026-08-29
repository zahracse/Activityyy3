/**
 * TestAccount.java
 *
 * A simple driver class with a main() method that creates AccountEnhanced
 * objects and prints results, so you can see each enhancement working.
 *
 * Place this file in the SAME folder as AccountEnhanced.java, then run
 * this file (not AccountEnhanced.java) in VS Code.
 */
public class TestAccount {

  public static void main(String[] args) {

      System.out.println("===== Enhancement 1 & 3: Age + Minimum Balance on Creation =====");
      // age 17 -> should become 18, balance 300 -> should become 500 (Savings min)
      AccountEnhanced acc1 = new AccountEnhanced(101, "Zahra", 17, 300, "Savings");
      System.out.println("Age (expect 18): " + acc1.getAge());
      System.out.println("Balance (expect 500.0): " + acc1.getBalance());

      System.out.println();
      System.out.println("===== Enhancement 2: Account Type Validation =====");
      // "Fixed" is invalid -> should default to "Savings"
      AccountEnhanced acc2 = new AccountEnhanced(102, "Rutba", 22, 2000, "Fixed");
      System.out.println("Account Type (expect Savings): " + acc2.getAccountType());

      // valid "Current" with balance below its minimum -> should bump to 1000
      AccountEnhanced acc3 = new AccountEnhanced(103, "Hannah", 25, 400, "Current");
      System.out.println("Account Type (expect Current): " + acc3.getAccountType());
      System.out.println("Balance (expect 1000.0): " + acc3.getBalance());

      System.out.println();
      System.out.println("===== Enhancement 6: PIN Protection =====");
      System.out.println("hasPin before setPin (expect false): " + acc1.hasPin());
      System.out.println("setPin(12) invalid (expect false): " + acc1.setPin(12));      // too short
      System.out.println("setPin(1234) valid (expect true): " + acc1.setPin(1234));
      System.out.println("hasPin after setPin (expect true): " + acc1.hasPin());
      System.out.println("verifyPin(1234) correct (expect true): " + acc1.verifyPin(1234));
      System.out.println("verifyPin(9999) wrong (expect false): " + acc1.verifyPin(9999));

      System.out.println();
      System.out.println("===== Enhancement 4: Minimum Balance Enforcement on Withdrawal =====");
      // acc1 has balance 500, minimum for Savings is 500 -> withdrawing anything should fail
      System.out.println("withdraw(50, 1234) would breach minimum (expect false): "
              + acc1.withdraw(50, 1234));
      System.out.println("Balance unchanged (expect 500.0): " + acc1.getBalance());

      // deposit first so there's room to withdraw
      System.out.println("deposit(200) (expect true): " + acc1.deposit(200));
      System.out.println("Balance now (expect 700.0): " + acc1.getBalance());
      System.out.println("withdraw(100, 1234) now succeeds (expect true): "
              + acc1.withdraw(100, 1234));
      System.out.println("Balance after withdrawal (expect 600.0): " + acc1.getBalance());

      System.out.println();
      System.out.println("===== Enhancement 5: Account Status Management =====");
      System.out.println("closeAccount() (expect true): " + acc1.closeAccount());
      System.out.println("closeAccount() again (expect false, already closed): " + acc1.closeAccount());
      System.out.println("deposit(100) while inactive (expect false): " + acc1.deposit(100));
      System.out.println("withdraw(50, 1234) while inactive (expect false): "
              + acc1.withdraw(50, 1234));
      System.out.println("reopenAccount() (expect true): " + acc1.reopenAccount());
      System.out.println("reopenAccount() again (expect false, already active): " + acc1.reopenAccount());
      System.out.println("deposit(100) after reopening (expect true): " + acc1.deposit(100));
  }
}