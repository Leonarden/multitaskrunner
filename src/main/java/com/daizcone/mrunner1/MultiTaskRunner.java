package com.daizcone.mrunner1;

import java.util.Queue;

public class MultiTaskRunner implements Command {

	
	public MultiTaskRunner() {
		
	}
	
	@Override
	public void runTasks(Integer multitaskInterval) {
		
		System.out.println(" Running multi tasks at Intervals of (ms): " + multitaskInterval);
	
	try {
		Queue<TaskDescriptor> taskList = TaskRepositoryService.getRepository().get(multitaskInterval);
		TaskDescriptor ts = null;
		while(!taskList.isEmpty()){
			
			ts = taskList.poll(); /*gets and removes from*/
			
			MultiTask aTask = MultiTaskFactory.getInstance(ts); /*Factory Method*/
			Thread t = new Thread(aTask);
			System.out.println(" Executing from MultiTask, of type: " + ts.toString() + " Corresponding with: " + aTask.toString() + " Sleeping interval is (ms): " + multitaskInterval );
			
			t.start();
			
			Thread.sleep((long) multitaskInterval);
		}
		
		
	}catch(InterruptedException ie) {
		ie.printStackTrace();
	}
	
	
	}

}
