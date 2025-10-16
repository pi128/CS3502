/**
 * Priority Round Robin Scheduling Algorithm
 * 
 * Not implemented in Phase 1
 */
import java.util.*;

public class PriorityRR implements Algorithm {
    private List<Task> queue;
    
    public PriorityRR(List<Task> queue) {
        this.queue = new ArrayList<>(queue);
    }
    
    public void schedule() {
        System.out.println("Priority Round Robin scheduling not implemented in Phase 1");
    }
    
    public Task pickNextTask() {
        return null;
    }
}
