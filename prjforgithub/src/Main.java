import java.util.HashMap;
import java.util.Scanner;
import java.util.stream.Stream;

class giris{
    double amount;
    String fromCurrency;
    String toCurrency;
    String yeniden;
    double resul;
    double amountt;
    String fromm;
    String too;


    public void A(double amount, String fromCurrency, String toCurrency,String yeniden,double resul,double amountt, String fromm,String too){
        this.amount = amount;
        this.fromCurrency = fromCurrency;
        this.toCurrency = toCurrency;
        this.yeniden = yeniden;
        this.resul = resul;
        this.amountt = amountt;
        this.fromm = fromm;
        this.too = too;

    }
}


public class Main {
    public static void main(String[] args) {

        Scanner scn = new Scanner(System.in);
        HashMap<String, Double> obj = new HashMap<>();

        giris deyer = new giris();

        obj.put("USD", 1.16);
        obj.put("EUR", 0.99);


        System.out.println("Enter amount:");
        double amount = scn.nextDouble();
        scn.nextLine();

        System.out.println("From currency:");
        String from = scn.nextLine().toUpperCase();

        System.out.println("To currency:");
        String to = scn.nextLine().toUpperCase();

        double resul = amount * (obj.get(to) / obj.get(from));


        System.out.println(resul);

        System.out.println("Do you want Convert again" + " " + "yes" + " " + "or" + " " + "no");
        String yeniden = scn.nextLine();

        while (true) {

            System.out.println("Enter amount:");
            double amountt = scn.nextDouble();
            scn.nextLine();

            System.out.println("From currency:");
            String fromm = scn.nextLine().toUpperCase();

            System.out.println("To currency:");
            String too = scn.nextLine().toUpperCase();

            double resull = amountt * (obj.get(too) / obj.get(fromm));

            System.out.println(resull);

            System.out.println("Do you want Convert again (yes/no)?");
            yeniden = scn.nextLine().toLowerCase();

            if (yeniden.equals("no")) {
                break;
            }
        }


    }
}


//Currency Converter
//result = amount * (rate[to] / rate[from])

