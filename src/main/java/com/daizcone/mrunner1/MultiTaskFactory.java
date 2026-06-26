package com.daizcone.mrunner1;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;


public class MultiTaskFactory {

	public static Map<TaskDescriptor, Long> nFactoryInstances = new ConcurrentHashMap<>(); 
	
	public static void initializeNFactoryInstances() {
		nFactoryInstances.put(TaskDescriptor.FAST, 0l);
		nFactoryInstances.put(TaskDescriptor.WAIT, 0l);
		nFactoryInstances.put(TaskDescriptor.THINK, 0l);
	}
	public static MultiTask getInstance(TaskDescriptor tdes) {
		AbstractMultiTask mt = null;
		Task t = null;
	    final Integer [] RANGES = {100,300,1000}; /* ranges for tasks IDs we simulate time of processing in millisecond */  
		int [] MINOFFSETS = {0,100,500};
		Integer tId = -1;
		Long globalCounter = -1l;
		
		if(nFactoryInstances.isEmpty())
			initializeNFactoryInstances();
		
		
		switch(tdes) {
		case FAST:
			globalCounter = incInstances(TaskDescriptor.FAST);
			
			tId = (int) (1000*Math.random())%RANGES[0] + 1;
			
			if(tId<MINOFFSETS[0])
				tId+=MINOFFSETS[0];
			
			t = new Task(tId);	
			mt = new FastMultiTask(globalCounter.intValue(),TaskDescriptor.FAST,t);
			
			break;
		case WAIT:
			globalCounter = incInstances(TaskDescriptor.WAIT);
			
			tId = (int) (1000*Math.random())%RANGES[1] + 1;
			if(tId<MINOFFSETS[1])
				tId+=MINOFFSETS[1];
			
			t = new Task(tId);
			mt = new WaitMultiTask(globalCounter.intValue(),TaskDescriptor.WAIT,t);
			
			break;		
		case THINK:
			globalCounter = incInstances(TaskDescriptor.THINK);
			
			tId = (int) (1000*Math.random())%RANGES[2] + 1;
			
			if(tId<MINOFFSETS[2])
				tId+=MINOFFSETS[2];
			
			t = new Task(tId);
			mt = new ThinkMultiTask(globalCounter.intValue(),TaskDescriptor.THINK,t);
			break;			
		default:
			
			System.err.println("No task created, returning null");
				
		}
		System.out.printf(" Counter for TAskDescriptor is : " + globalCounter + "  of descriptor  "+ tdes.toString());
		
		return mt;
	}
	
	private static  Long incInstances(TaskDescriptor td) { 	
		Long count = null;
		count = nFactoryInstances.get(td);
		synchronized(nFactoryInstances) {
				count++;
				nFactoryInstances.put(td, count);
		}
		return count;
	
	}

}
