package com.daizcone.mrunner1;

import java.util.Queue;
import java.util.Iterator;
import java.util.Map;

public class App {
	
	public static void main(String [] args) throws Exception {
		
		TaskRepositoryService.loadInternalRepository();
		
		Map<Integer,Queue<TaskDescriptor>> taskRepository = TaskRepositoryService.getRepository();
		MultiTaskRunner runner = null;
		
		if(taskRepository!=null && !taskRepository.isEmpty()) {
			runner = new MultiTaskRunner();
			Integer multiTaskId = -1;
			Iterator<Integer> iter = taskRepository.keySet().iterator();
			int i = 0;
			int size = taskRepository.keySet().size();
			while(iter.hasNext()) {
				multiTaskId = iter.next();
				runner.runTasks(multiTaskId);
				System.out.println(" Running multitasks "+ (i+1 ) +" of " + size + " with a sleep interval of (ms) : " + multiTaskId + "  ");
				i++;
			}
		}else {
			System.err.println("No tasks generated in task repository.");
		}
		
		System.exit(0);
	}

}
