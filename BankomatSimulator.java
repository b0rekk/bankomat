import java.util.*;

class Account {
    private String cardNumber;
    private String pin;
    private double balance;

    public Account(String cardNumber, String pin, double balance) {
        this.cardNumber = cardNumber;
        this.pin = pin;
        this.balance = balance;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public boolean checkPin(String pin) {
        return this.pin.equals(pin);
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0)
            balance += amount;
    }

    public boolean withdraw(double amount) {
        if (amount > balance) return false;
        balance -= amount;
        return true;
    }
}

class ATM {
    private Map<String, Account> accounts;
    private Account currentAccount;
    private int[] denominations = {200, 100, 50, 20, 10};

    public ATM() {
        accounts = new HashMap<>();
        // przykładowe konta
        accounts.put("1111-2222-3333-4444", new Account("1111-2222-3333-4444", "1234", 1500.00));
        accounts.put("5555-6666-7777-8888", new Account("5555-6666-7777-8888", "4321", 800.00));
        accounts.put("9999-0000-1111-2222", new Account("9999-0000-1111-2222", "1111", 2500.00));
    }

    public boolean insertCard(String cardNumber, String pin) {
        Account acc = accounts.get(cardNumber);
        if (acc != null && acc.checkPin(pin)) {
            currentAccount = acc;
            System.out.println("Zalogowano pomyślnie!");
            return true;
        } else {
            System.out.println("Błędny numer karty lub PIN.");
            return false;
        }
    }

    public void ejectCard() {
        currentAccount = null;
        System.out.println("Karta została wyjęta.\n");
    }

    public void showBalance() {
        System.out.printf("Stan konta: %.2f PLN%n", currentAccount.getBalance());
    }

    public void withdrawCash(double amount) {
        if (amount <= 0) {
            System.out.println("Kwota musi być dodatnia.");
            return;
        }

        if (!currentAccount.withdraw(amount)) {
            System.out.println("Brak wystarczających środków na koncie!");
            return;
        }

        System.out.printf("Wypłacono %.2f PLN w następujących nominałach:%n", amount);
        double remaining = amount;
        for (int denom : denominations) {
            int count = (int)(remaining / denom);
            if (count > 0) {
                System.out.println(denom + " PLN x " + count);
                remaining -= denom * count;
            }
        }
    }

    public void depositCash(double amount) {
        if (amount <= 0) {
            System.out.println("Kwota musi być dodatnia.");
            return;
        }
        currentAccount.deposit(amount);
        System.out.printf("Wpłacono %.2f PLN%n", amount);
    }

    public void topUpPhone(String number, double amount) {
        if (amount <= 0) {
            System.out.println("Niepoprawna kwota doładowania.");
            return;
        }
        if (!currentAccount.withdraw(amount)) {
            System.out.println("Brak środków na koncie!");
            return;
        }
        System.out.printf("Doładowano numer %s kwotą %.2f PLN%n", number, amount);
    }
}

public class BankomatSimulator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ATM atm = new ATM();

        System.out.println("=== Witaj w bankomacie ===");
        System.out.print("Podaj numer karty: ");
        String card = sc.nextLine();
        System.out.print("Podaj PIN: ");
        String pin = sc.nextLine();

        if (!atm.insertCard(card, pin)) return;

        int opcja;
        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Sprawdź stan konta");
            System.out.println("2. Wypłać gotówkę");
            System.out.println("3. Wpłać gotówkę");
            System.out.println("4. Doładuj telefon");
            System.out.println("5. Wyjmij kartę i zakończ");

            System.out.print("Wybierz opcję: ");
            opcja = sc.nextInt();

            switch (opcja) {
                case 1:
                    atm.showBalance();
                    break;
                case 2:
                    System.out.print("Podaj kwotę do wypłaty: ");
                    double w = sc.nextDouble();
                    atm.withdrawCash(w);
                    break;
                case 3:
                    System.out.print("Podaj kwotę do wpłaty: ");
                    double d = sc.nextDouble();
                    atm.depositCash(d);
                    break;
                case 4:
                    sc.nextLine(); // czyszczenie bufora
                    System.out.print("Podaj numer telefonu: ");
                    String nr = sc.nextLine();
                    System.out.print("Podaj kwotę doładowania: ");
                    double a = sc.nextDouble();
                    atm.topUpPhone(nr, a);
                    break;
                case 5:
                    atm.ejectCard();
                    System.out.println("Dziękujemy za skorzystanie z bankomatu!");
                    break;
                default:
                    System.out.println("Niepoprawna opcja.");
            }
        } while (opcja != 5);

        sc.close();
    }
}
