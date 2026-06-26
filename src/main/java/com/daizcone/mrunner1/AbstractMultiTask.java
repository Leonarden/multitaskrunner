package com.daizcone.mrunner1;

public abstract class AbstractMultiTask implements MultiTask {

	Integer multiTaskId = -1;
	TaskDescriptor descriptor;
	Integer thisTaskId;
	Task task;
	public AbstractMultiTask(Integer mTaskId, TaskDescriptor td,Task t) {
		// TODO Auto-generated constructor stub
		multiTaskId = mTaskId;
		descriptor = td;
		thisTaskId = t.hashCode();
		this.task = t;
	}
	
	@Override
	public void run() {
	
		try {
			System.out.println(" Executing TASK: (multitaskId->" + multiTaskId + " descriptor-> " + descriptor + " thisTaskId-> " + this.task.getId()+")");
		
			this.task.solveProblem();
		
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}


}
