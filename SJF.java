/**
 * Shortest Job First (SJF) Scheduling Algorithm
 *
 * Tasks are scheduled in order of the length of the tasks' next CPU burst.
 * The task with the shortest burst time gets the CPU first.
 */
import java.util.*;

public class SJF implements Algorithm {
    private List<Task> queue;
    
    public SJF(List<Task> queue) {
        this.queue = new ArrayList<>(queue);
    }
    
    /**
     * Invokes the scheduler
     */
    public void schedule() {
        System.out.println("SJF Scheduling\n");
        
        List<Task> sortedQueue = new ArrayList<>(queue);
        sortedQueue.sort(Comparator.comparingInt(Task::getBurst));
        
        int currentTime = 0;
        int totalWaitingTime = 0;
        int totalTurnaroundTime = 0;
        int totalResponseTime = 0;
        
        for (Task task : sortedQueue) {
            int responseTime = currentTime;
            int waitingTime = currentTime;
            
            System.out.println("Will run " + task);
            CPU.run(task, task.getBurst());
            
            currentTime += task.getBurst();
            int turnaroundTime = currentTime;
            
            System.out.println("Task " + task.getName() + " finished.\n");
            
            totalWaitingTime += waitingTime;
            totalTurnaroundTime += turnaroundTime;
            totalResponseTime += responseTime;
        }
        
        System.out.println("SJF Scheduling Summary:");
        System.out.println("Average Waiting Time: " + (double)totalWaitingTime / sortedQueue.size());
        System.out.println("Average Turnaround Time: " + (double)totalTurnaroundTime / sortedQueue.size());
        System.out.println("Average Response Time: " + (double)totalResponseTime / sortedQueue.size());
    }
    
    /**
     * Selects the next task using the appropriate scheduling algorithm
     */
    public Task pickNextTask() {
        if (queue.isEmpty()) {
            return null;
        }
        
        Task shortestTask = queue.get(0);
        int shortestIndex = 0;
        
        for (int i = 1; i < queue.size(); i++) {
            if (queue.get(i).getBurst() < shortestTask.getBurst()) {
                shortestTask = queue.get(i);
                shortestIndex = i;
            }
        }
        
        queue.remove(shortestIndex);
        return shortestTask;
    }
}
