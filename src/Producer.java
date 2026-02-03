import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.Semaphore;
public class Producer extends Thread{
    private Buffer buffer;
    public Producer(Buffer buffer){
        this.buffer=buffer;
    }

    @Override
    public void run() {
        int value =0;
        try {
            while (true){
                buffer.produce(value++);
                Thread.sleep(500);

            }
        }catch (InterruptedException e){
            e.printStackTrace();
        }
    }
}
