import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.Semaphore;
public class Buffer {
    private Queue<Integer> queue = new LinkedList<>();
    private final int size=5;

    private Semaphore empty = new Semaphore(size);
    private Semaphore full = new Semaphore(0);
    private Semaphore mutex = new Semaphore(1);

    public void produce(int value)throws InterruptedException{
        empty.acquire();
        mutex.acquire();

        queue.add(value);
        System.out.println("prodotto: " + value + " coda:" + queue.size());

        mutex.release();
        full.release();

    }
    public int consume() throws InterruptedException{
        full.acquire();
        mutex.acquire();

        try {
            int value = queue.remove();
            System.out.println("consumato: " + value + " coda: " + queue.size());
            return value;
        } finally {
            mutex.release();
            empty.release();
        }


    }

}
