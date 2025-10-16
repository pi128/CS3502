# Phase 1: Scheduling Algorithms Report

## Project Overview
This report presents the implementation and analysis of two CPU scheduling algorithms:
- **First-Come, First-Served (FCFS)**
- **Shortest Job First (SJF)**

## Implementation Details

### FCFS Algorithm
- **Principle**: Tasks are executed in the order they arrive (FIFO)
- **Selection Criteria**: First task in the queue gets the CPU
- **Implementation**: Uses ArrayList to maintain task order

### SJF Algorithm
- **Principle**: Tasks with shortest CPU burst time are executed first
- **Selection Criteria**: Task with minimum burst time gets priority
- **Implementation**: Sorts tasks by burst time before execution

## Test Data
The algorithms were tested with the following task set:
```
T1: Priority 4, Burst 20ms
T2: Priority 3, Burst 25ms
T3: Priority 3, Burst 25ms
T4: Priority 5, Burst 15ms
T5: Priority 5, Burst 20ms
T6: Priority 1, Burst 10ms
T7: Priority 3, Burst 30ms
T8: Priority 10, Burst 25ms
```

## Results Comparison

| Algorithm | Avg Waiting Time | Avg Turnaround Time | Avg Response Time |
|-----------|------------------|---------------------|-------------------|
| FCFS      | 73.125 ms        | 94.375 ms           | 73.125 ms         |
| SJF       | 61.25 ms         | 82.5 ms             | 61.25 ms          |

## Analysis

### FCFS Results
- **Execution Order**: T1 → T2 → T3 → T4 → T5 → T6 → T7 → T8
- **Characteristics**: 
  - Simple and fair (first come, first served)
  - Higher average waiting time due to potential convoy effect
  - No starvation (all tasks eventually get CPU)

### SJF Results
- **Execution Order**: T6 → T4 → T1 → T5 → T2 → T3 → T8 → T7
- **Characteristics**:
  - Optimal for minimizing average waiting time
  - Better performance than FCFS (16.2% improvement in waiting time)
  - Potential starvation for longer tasks

## Performance Comparison
- **SJF outperforms FCFS** by reducing average waiting time by 11.875ms (16.2% improvement)
- **SJF reduces turnaround time** by 11.875ms (12.6% improvement)
- **Response times are identical** for both algorithms in this non-preemptive scenario

## Files Generated
1. `fcfs_output.txt` - Complete FCFS execution trace
2. `sjf_output.txt` - Complete SJF execution trace
3. `FCFS.java` - FCFS algorithm implementation
4. `SJF.java` - SJF algorithm implementation

## Conclusion
Both algorithms successfully implemented and tested. SJF demonstrates superior performance metrics while FCFS provides fairness and simplicity. The results confirm theoretical expectations where SJF minimizes average waiting time at the cost of potential starvation.
