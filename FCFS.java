/**
 * First-Come, First-Served (FCFS) Scheduling Algorithm
 *
 * Tasks are scheduled in the order they arrive.
 * The first task to request the CPU gets it first.
 */
import java.util.*;

public class FCFS implements Algorithm {
    private List<Task> queue;
    
    public FCFS(List<Task> queue) {
        this.queue = new ArrayList<>(queue);
    }
    
    /**
     * Invokes the scheduler
     */
    public void schedule() {
        System.out.println("FCFS Scheduling\n");
        
        int currentTime = 0;
        int totalWaitingTime = 0;
        int totalTurnaroundTime = 0;
        int totalResponseTime = 0;
        
        for (Task task : queue) {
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
        
        System.out.println("FCFS Scheduling Summary:");
        System.out.println("Average Waiting Time: " + (double)totalWaitingTime / queue.size());
        System.out.println("Average Turnaround Time: " + (double)totalTurnaroundTime / queue.size());
        System.out.println("Average Response Time: " + (double)totalResponseTime / queue.size());
    }
    
    /**
     * Selects the next task using the appropriate scheduling algorithm
     */
    public Task pickNextTask() {
        if (queue.isEmpty()) {
            return null;
        }
        
        Task nextTask = queue.get(0);
        queue.remove(0);
        return nextTask;
    }
}
