package Model;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

public class Server implements Runnable {
    private BlockingQueue<Task> tasks;
    private AtomicInteger waitingPeriod;
    public Server() {
        tasks = new LinkedBlockingQueue<>();
        waitingPeriod = new AtomicInteger(0);
    }
    public Task[] getTasks() {

        return tasks.toArray(new Task[0]);
    }
    public int getWaitingPeriod() {
        return waitingPeriod.get();
    }
    public int getTaskCount() {
        return tasks.size();
    }
    public void addTask(Task newTask) {
        tasks.add(newTask);
        waitingPeriod.addAndGet(newTask.getServiceTime());
    }
    @Override
    public void run() {
        while (true) {
            Task task = null;
            try {

                task = tasks.peek();
                if (task != null) {
                    int remainingTime = task.getServiceTime();
                    while (remainingTime > 0) {
                        try {
                            Thread.sleep(1000);
                            remainingTime--;
                            waitingPeriod.decrementAndGet();
                            task.setServiceTime(remainingTime);

                        } catch (InterruptedException e) {
                            task.setServiceTime(remainingTime);
                            Thread.currentThread().interrupt();
                            break;
                        }
                    }
                    if (remainingTime == 0) {
                        tasks.poll();
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

        }
    }
    public String toString()
    {
        return tasks+", waitingPeriod="+waitingPeriod;
    }

}
