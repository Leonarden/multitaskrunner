package com.daizcone.mrunner1;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.Queue;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class TaskRepositoryService  {

	/*Implemented as  Singleton*/
	/**
	 * A Task Repository is a Concurrent Map that has  Keys indicating Number of milliseconds of sleep-time between each task executed,
	 *  these Task are contained in a List.
	 * Each Map value is a list that contains, for this example, 3 different types of Task, with a Min. and a Max. time of execution (boundaries)
	 *  for each of the types.(here called: WAIT, FAST, THINK),
	 * This allows to pre-establish  a " behavior for each of the map values"
	 * Key1: indicates a separator sleep time of 200ms, and there is a list containing 3 Tasks that will be executed concurrently.
	 * Key2:...
	 * KeyN:
	 * @Goal: We want to Schedule Tasks and link with a deterministic behavior. a priori in time consumption.
	 * 
	 * */
    static Map<Integer,Queue<TaskDescriptor>> repository = null;	
	static final int MINSLEEPINTERVAL = 50; 
    static final int MAXSLEEPINTERVAL = 200; /* sleep interval between each task in a Queue*/
    private TaskRepositoryService() {
    	
    }
	public static void setRepository(Map<Integer,Queue<TaskDescriptor>> newTaskRepo) { 
		repository = newTaskRepo;
	}
	
	/**
	 * Loads a default Concurrent Map repository.
	 * 
	 * */
	public static void loadInternalRepository() throws Exception{
		Integer randSleepIdInterval = 0;
	
		repository = new ConcurrentHashMap<>();
		
		Queue<TaskDescriptor> tasksordering = new LinkedBlockingQueue<>();
		tasksordering.add(TaskDescriptor.THINK);
		tasksordering.add(TaskDescriptor.THINK);
		tasksordering.add(TaskDescriptor.FAST);
		randSleepIdInterval = setDistinctSleepInterval(); /* 200ms for first group of tasks*/
		
		repository.put(randSleepIdInterval, tasksordering);
		
		tasksordering = new LinkedBlockingQueue<>();
		tasksordering.add(TaskDescriptor.WAIT);
		tasksordering.add(TaskDescriptor.THINK);
		tasksordering.add(TaskDescriptor.FAST);
		randSleepIdInterval = setDistinctSleepInterval(); /* 200ms second group*/
		
		repository.put(randSleepIdInterval, tasksordering);
		
		tasksordering = new LinkedBlockingQueue<>();
		tasksordering.add(TaskDescriptor.WAIT);
		tasksordering.add(TaskDescriptor.WAIT);
		tasksordering.add(TaskDescriptor.THINK);
		randSleepIdInterval = setDistinctSleepInterval(); /**/
		
		repository.put(randSleepIdInterval, tasksordering);
		
		
		
	}
	
	public static Map<Integer,Queue<TaskDescriptor>> getRepository(){
		/*log*/
		if(repository==null)
			System.err.println("Repository hasn't been SET");
		return repository;
	}

	private static Integer setDistinctSleepInterval( ) {
		Integer v = 0;
		int MXNumIter = 200;
		try {
			while(MXNumIter>0) {
				v = (int) ((1000* Math.random()) % MAXSLEEPINTERVAL);
				if(v<MINSLEEPINTERVAL)
					v+=MINSLEEPINTERVAL;
				if(!repository.containsKey(v))
					break;
				else
					MXNumIter--;
			}
			if(MXNumIter==0) {
				v = null;
				throw new Exception("Exception generating repository Keys.");
		
			}
		
		}catch(Exception ex) {
				ex.printStackTrace();
		}
		return v;
	}
	
}
