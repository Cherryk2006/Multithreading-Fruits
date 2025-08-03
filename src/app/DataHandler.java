package app;

import java.util.concurrent.atomic.AtomicInteger;

public class DataHandler {

    String[] fruits = new DataRepository().getData();

    public void getOutput() {
        synchronized (this) {
            StringBuilder sb = new StringBuilder();
            int count = 1;
            for (String fruit : fruits) {
                sb.append(String.format("(%d) %s ", count++, fruit));
            }
            System.out.println(Thread.currentThread().getName() + ": " + sb);
        }
    }
}
