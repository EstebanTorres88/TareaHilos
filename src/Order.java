import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.Callable;

public class Order implements Callable<String>{
    private int orderNumber;
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
    public Order(int orderNumber){
        this.orderNumber = orderNumber;
    }

    @Override
    public String call() throws Exception {
        LocalTime startTime = LocalTime.now();
        System.out.println(String.format("Pedido # %d,  Iniciado por: %s  a  las %s \n ", orderNumber, Thread.currentThread().getName(), startTime.format(formatter)));
        
        Thread.sleep(3000);

        LocalTime endTime = LocalTime.now();
        System.out.println(String.format("Pedido # %d,  Finalizado por: %s  a  las %s \n ", orderNumber, Thread.currentThread().getName(), endTime.format(formatter)));

        return String.format("Pedido # %d completado \n", orderNumber);
    }
}
