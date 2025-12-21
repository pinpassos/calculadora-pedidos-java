import java.util.Locale;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        System.out.println("Digite o nome do cliente:");
        Client client = new Client();
        client.name = scanner.nextLine();

        System.out.println("Digite a quantdade de itens:");
        Order order = new Order();
        order.quantity = scanner.nextInt();
        ;

        for (int i = 0; i < order.quantity; i++) {
            System.out.printf("Digite o preço do produto %d:%n", i + 1);
            order.totalPrice += scanner.nextDouble();
        }

        OrderCalculator orderCalculator = new OrderCalculator();
        order.finalPrice = orderCalculator.applyDiscount(order.totalPrice);
        double discount = order.totalPrice - order.finalPrice;

        System.out.printf("Cliente: %s%n", client.name);
        System.out.printf("Preço total: %.3f%n", order.totalPrice);
        System.out.printf("Desconto aplicado: %.2f%n", discount);
        System.out.printf("Preço final com desconto: %.2f%n", order.finalPrice);
    }
}
