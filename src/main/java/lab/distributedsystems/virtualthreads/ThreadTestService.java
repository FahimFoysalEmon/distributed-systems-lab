package lab.distributedsystems.virtualthreads;

import org.springframework.stereotype.Service;

import java.util.concurrent.Executors;
import java.util.concurrent.Future;

@Service
public class ThreadTestService {

    public String process() throws InterruptedException {

        Thread currentThread = Thread.currentThread();

        System.out.println("NORMAL Thread: " + currentThread);
        System.out.println("NORMAL Thread Is Virtual: " +
                currentThread.isVirtual());

        Thread.sleep(2000);

        return "Request processed successfully";
    }



    public String runVirtualThread() throws Exception {

        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {

            Future<String> future = executor.submit(() -> {

                Thread currentThread = Thread.currentThread();

                System.out.println("RUN VIRTUAL Thread: " + currentThread);
                System.out.println("RUN VIRTUAL Is Virtual: " + currentThread.isVirtual());

                Thread.sleep(2000);

                return "Executed by a virtual thread!";
            });

            return future.get();
        }
    }
}
