import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        String product1 = "Computer";
        String product2 = "Office desk";

        int age = 32;
        int code = 5390;
        char gender = 'F';
        double price1 = 2100.0;
        double price2 = 650.50;
        double priceF = price1 + price2;
        System.out.printf("João are %d, code %d and gender: %c %n", age, code, gender);
        System.out.printf("João wish buy a %s and a %s The prices are: %.2f and %.2f = %.2f" + price1 + price2,product1,product2,price1,price2,priceF);

    }
}