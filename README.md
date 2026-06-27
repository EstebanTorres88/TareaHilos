# Sistema de Procesamiento de Pedidos con Thread Pool

## Descripción
Aplicación Java que simula un sistema de procesamiento de pedidos concurrente
utilizando un Thread Pool de 3 hilos mediante ExecutorService.

## Clases

### `Order.java`
Representa un pedido individual como una tarea concurrente. Implementa
`Callable<String>` para poder ejecutarse en un hilo separado y retornar
un resultado. Dentro de su método `call()` registra el número de pedido,
el nombre del hilo que lo procesa, la hora de inicio y la hora de
finalización, simulando el tiempo de procesamiento con `Thread.sleep()`.

### `OrderProccesor.java`
Gestiona el ciclo de vida de los pedidos y el Thread Pool. Es responsable
de crear el `ExecutorService` con exactamente 3 hilos, enviar cada pedido
al pool mediante `submit()`, almacenar los objetos `Future<String>` para
recuperar los resultados, esperar que todos los pedidos finalicen y cerrar
el executor ordenadamente con `shutdown()`.

### `Main.java`
Punto de entrada de la aplicación. Se encarga únicamente de crear los 10
pedidos, instanciar el `OrderProccesor` y coordinar la ejecución llamando
a `process()`, `getResults()` y `closeProccessor()` en orden.
