/**
 * Priority Scheduling Algorithm
 * 
 * Not implemented in Phase 1
 */
import java.util.*;

public class Priority implements Algorithm {
    private List<Task> queue;
    
    public Priority(List<Task> queue) {
        this.queue = new ArrayList<>(queue);
    }
    
    public void schedule() {
        System.out.println("Priority scheduling not implemented in Phase 1");
    }
    
    public Task pickNextTask() {
        return null;
    }
}
