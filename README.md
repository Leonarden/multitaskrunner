#Multitaskrunner

###Author: Daizcone
###Date: June-25-2026

##Vision
With this Simulation we will approach  a task executor that depends on a service providing a Map with the time restrictions (in milliseconds) for
an approximate deterministic execution of Tasks of different types. We simulate in this case 3 types: WAIT, FAST, THINK tasks. That will have each its time restriction
RANGES (min and max). 
Service also would establish a Sleep interval before launching a Task from one of the different Queues.  
Considering that there won't exist same sleep intervals, it's also a KEY for the corresponding Queue of different tasks, that the Service provides. (there is a default loader for the repository, that can be configured differently. (for example purposes, 3 tasks descriptors, per Queue have been used. 
Multitasks are loaded from a MultitaskFactory using a TaskDescriptor and then concurrently executed.  

##Assets
App.java

TaskDescriptor.java

AbstractMultiTask.java
FastMultiTask.java
WaitMultiTask.java
ThinkMultiTask.java

Task.java

MultiTaskFactory.java

Command.java
MultiTaskRunner.java

TaskRepositoryService.java

##Output1 (With random execution times (milliseconds) in ranges)
Running multi tasks at Interval= 82
 Counter  and TAskDescriptor : 1   WAITExecuting from MultiTask, of type: WAIT Corresponding with: com.daizcone.mrunner1.WaitMultiTask@7dc222ae Sleeping interval is (ms): 82
Executing TASK: (multitaskId->1 descriptor-> WAIT thisTaskId-> 278
Solving problem that will take (ms): 278
 Counter  and TAskDescriptor : 1   THINKExecuting from MultiTask, of type: THINK Corresponding with: com.daizcone.mrunner1.ThinkMultiTask@6483f5ae Sleeping interval is (ms): 82
Executing TASK: (multitaskId->1 descriptor-> THINK thisTaskId-> 548
Solving problem that will take (ms): 548
 Counter  and TAskDescriptor : 1   FASTExecuting from MultiTask, of type: FAST Corresponding with: com.daizcone.mrunner1.FastMultiTask@73d4cc9e Sleeping interval is (ms): 82
Executing TASK: (multitaskId->1 descriptor-> FAST thisTaskId-> 41
Solving problem that will take (ms): 41
Running multitasks 1 of 3 with a sleep interval of (ms) : 82  
Running multi tasks at Interval= 100
 Counter  and TAskDescriptor : 2   WAITExecuting from MultiTask, of type: WAIT Corresponding with: com.daizcone.mrunner1.WaitMultiTask@5427c60c Sleeping interval is (ms): 100
Executing TASK: (multitaskId->2 descriptor-> WAIT thisTaskId-> 197
Solving problem that will take (ms): 197
 Counter  and TAskDescriptor : 3   WAITExecuting from MultiTask, of type: WAIT Corresponding with: com.daizcone.mrunner1.WaitMultiTask@543e710e Sleeping interval is (ms): 100
Executing TASK: (multitaskId->3 descriptor-> WAIT thisTaskId-> 151
Solving problem that will take (ms): 151
 Counter  and TAskDescriptor : 2   THINKExecuting from MultiTask, of type: THINK Corresponding with: com.daizcone.mrunner1.ThinkMultiTask@3d0f8e03 Sleeping interval is (ms): 100
Executing TASK: (multitaskId->2 descriptor-> THINK thisTaskId-> 576
Solving problem that will take (ms): 576
Running multitasks 2 of 3 with a sleep interval of (ms) : 100  
Running multi tasks at Interval= 137
 Counter  and TAskDescriptor : 3   THINKExecuting from MultiTask, of type: THINK Corresponding with: com.daizcone.mrunner1.ThinkMultiTask@44f75083 Sleeping interval is (ms): 137
Executing TASK: (multitaskId->3 descriptor-> THINK thisTaskId-> 501
Solving problem that will take (ms): 501
 Counter  and TAskDescriptor : 4   THINKExecuting from MultiTask, of type: THINK Corresponding with: com.daizcone.mrunner1.ThinkMultiTask@43d7741f Sleeping interval is (ms): 137
Executing TASK: (multitaskId->4 descriptor-> THINK thisTaskId-> 931
Solving problem that will take (ms): 931
 Counter  and TAskDescriptor : 2   FASTExecuting from MultiTask, of type: FAST Corresponding with: com.daizcone.mrunner1.FastMultiTask@69379752 Sleeping interval is (ms): 137
Executing TASK: (multitaskId->2 descriptor-> FAST thisTaskId-> 61
Solving problem that will take (ms): 61
Running multitasks 3 of 3 with a sleep interval of (ms) : 137  

#####End

