import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class OrderProcesor {

    private ExecutorService executorService;
    private List<Future<String>> results;
    
    
    public OrderProcesor(){
        executorService = Executors.newFixedThreadPool(3);
        results = new ArrayList<>();
    }

    public void process(List<Order> orders){

        for (Order order : orders) {
            results.add(executorService.submit(order));
        }
    }


    public void getResults(){
    
        for (Future<String> future : results) {
             try {
                System.out.println(future.get());
            } catch (InterruptedException | ExecutionException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    public void closeProccessor(){
        executorService.shutdown();
    }


}
