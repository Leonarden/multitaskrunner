#Multitaskrunner

###Author: Daizcone
#####Date: June-25-2026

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
 Running multi tasks at Intervals of (ms): 97
 Counter for TAskDescriptor is : 1  of descriptor  THINK Executing from MultiTask, of type: THINK Corresponding with: com.daizcone.mrunner1.ThinkMultiTask@7dc222ae Sleeping interval is (ms): 97
 Executing TASK: (multitaskId->1 descriptor-> THINK thisTaskId-> 925)
Solving problem that will take (ms): 925
 Counter for TAskDescriptor is : 2  of descriptor  THINK Executing from MultiTask, of type: THINK Corresponding with: com.daizcone.mrunner1.ThinkMultiTask@8b87145 Sleeping interval is (ms): 97
 Executing TASK: (multitaskId->2 descriptor-> THINK thisTaskId-> 577)
Solving problem that will take (ms): 577
 Counter for TAskDescriptor is : 1  of descriptor  FAST Executing from MultiTask, of type: FAST Corresponding with: com.daizcone.mrunner1.FastMultiTask@382db087 Sleeping interval is (ms): 97
 Executing TASK: (multitaskId->1 descriptor-> FAST thisTaskId-> 89)
Solving problem that will take (ms): 89
 Running multitasks 1 of 3 with a sleep interval of (ms) : 97  
 Running multi tasks at Intervals of (ms): 162
 Counter for TAskDescriptor is : 1  of descriptor  WAIT Executing from MultiTask, of type: WAIT Corresponding with: com.daizcone.mrunner1.WaitMultiTask@5427c60c Sleeping interval is (ms): 162
 Executing TASK: (multitaskId->1 descriptor-> WAIT thisTaskId-> 145)
Solving problem that will take (ms): 145
 Counter for TAskDescriptor is : 2  of descriptor  WAIT Executing from MultiTask, of type: WAIT Corresponding with: com.daizcone.mrunner1.WaitMultiTask@543e710e Sleeping interval is (ms): 162
 Executing TASK: (multitaskId->2 descriptor-> WAIT thisTaskId-> 150)
Solving problem that will take (ms): 150
 Counter for TAskDescriptor is : 3  of descriptor  THINK Executing from MultiTask, of type: THINK Corresponding with: com.daizcone.mrunner1.ThinkMultiTask@3d0f8e03 Sleeping interval is (ms): 162
 Executing TASK: (multitaskId->3 descriptor-> THINK thisTaskId-> 710)
Solving problem that will take (ms): 710
 Running multitasks 2 of 3 with a sleep interval of (ms) : 162  
 Running multi tasks at Intervals of (ms): 69
 Counter for TAskDescriptor is : 3  of descriptor  WAIT Executing from MultiTask, of type: WAIT Corresponding with: com.daizcone.mrunner1.WaitMultiTask@44f75083 Sleeping interval is (ms): 69
 Executing TASK: (multitaskId->3 descriptor-> WAIT thisTaskId-> 173)
Solving problem that will take (ms): 173
 Counter for TAskDescriptor is : 4  of descriptor  THINK Executing from MultiTask, of type: THINK Corresponding with: com.daizcone.mrunner1.ThinkMultiTask@43d7741f Sleeping interval is (ms): 69
 Executing TASK: (multitaskId->4 descriptor-> THINK thisTaskId-> 599)
Solving problem that will take (ms): 599
 Counter for TAskDescriptor is : 2  of descriptor  FAST Executing from MultiTask, of type: FAST Corresponding with: com.daizcone.mrunner1.FastMultiTask@69379752 Sleeping interval is (ms): 69
 Executing TASK: (multitaskId->2 descriptor-> FAST thisTaskId-> 4)
Solving problem that will take (ms): 4
 Running multitasks 3 of 3 with a sleep interval of (ms) : 69  

#####End

