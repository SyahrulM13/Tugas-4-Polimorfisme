public class MainBank {
    public static void main(String[] args) {

        Bank bank = new Bank();
        BankBNI bni = new BankBNI();
        BankBCA bca = new BankBCA();

        // Overloading
        bank.transferUang(100000, "123456789");
        bank.transferUang(200000, "987654321", "Mandiri");
        bank.transferUang(300000, "111222333", "BRI", "Bayar Utang");

        bank.sukuBunga();
        System.out.println();

        // Overriding
        bni.sukuBunga();
        bni.transferUang(500000, "222333444", "bebas");

        System.out.println();

        bca.sukuBunga();
        bca.transferUang(750000, "555666777", "bebas");
    }
}
