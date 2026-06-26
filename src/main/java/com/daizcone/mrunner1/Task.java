package com.daizcone.mrunner1;

public class Task {

	private int id;
	
	public Task(int id){
		this.id = id;
	}
	
	public int getId() {
		return id;
	}
	
	public void solveProblem()throws Exception{
		
		System.out.println("Solving problem that will take (ms): "+ this.id);
	
		Thread.sleep((long) this.id );
		
	}

}
