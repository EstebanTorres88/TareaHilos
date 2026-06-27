import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Order order1 = new Order(222);
        Order order2 = new Order(555);
        Order order3 = new Order(333);
        Order order4 = new Order(444);
        Order order5 = new Order(888);
        Order order6 = new Order(420);
        Order order7 = new Order(111);
        Order order8 = new Order(666);
        Order order9 = new Order(777);
        Order order10 = new Order(100);

        OrderProcesor orderProccesor = new OrderProcesor();
        List<Order> orders = new ArrayList<>(
                Arrays.asList(order1, order2, order3, order4, order5, order6, order7, order8, order9, order10));

        orderProccesor.process(orders);

        orderProccesor.getResults();

        orderProccesor.closeProccessor();

    }

}
