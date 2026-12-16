package Threading;

import Java8.Threading;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.*;

public class ExecutorThreading {
     int cnt=0;
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorThreading th=new ExecutorThreading();
        ArrayList<Future<Integer>> list=new ArrayList<>();
        try (ExecutorService executor = Executors.newFixedThreadPool(5)) {
//        for (int i = 1; i <= 3; i++) {
//
//            int employeeId = i;
//
//            Callable<Integer> task = () -> {
//                System.out.println(
//                        "Calculating salary for employee " + employeeId
//                );
//
//                return employeeId * 10000;
//            };
//
//            list.add(executor.submit(task));
//        }
/*Race condition*/
            for (int i = 0; i < 5; i++) {

                executor.submit(() -> {

                    for (int j = 0; j < 1000000; j++) {
                        th.cnt++;
                    }

                });
            }


            executor.shutdown();
        }
        System.out.println(th.cnt);
        for(Future<Integer> f:list){
            System.out.println(f.get());
        }

    }
}
