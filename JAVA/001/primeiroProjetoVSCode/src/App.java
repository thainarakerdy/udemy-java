import java.util.Locale;

public class App {
    
    public static void main(String[] args) throws Exception {
        int y = 32;
        double x = 10.35784;
        System.out.println("Hello, World!");
        System.out.println("Good morning");
        System.out.println(y);
        System.out.println(x);
        System.out.printf("%.2f%n", x);
        System.out.printf("%.4f%n", x);
        Locale.setDefault(Locale.US);
        System.out.printf("%.4f%n", x);
        System.out.println("RESULTADO = " + x + " METROS");
        System.out.printf("RESULTADO = %.2f metros%n", x);

        String name = "Maria";
        int age = 31;
        Double renda = 4000.0;
        System.out.printf("%s tem %d anos e ganha R$ %.2f reais%n", name, age, renda);

    }
}
