package dao;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

import model.Task;

public class DAOtaskImpl implements DAOtask {

	          
		static HashSet<Task> task = new HashSet<Task>();
		static {
		 Task obj1 = new Task(1, "Walking");
		 Task obj2 = new Task(2, "Running");
		 Task obj3 = new Task(3, "Cycling");
		 Task obj4 = new Task(4, "Swimming");
		 Task obj5 = new Task(5, "Reading");
		 Task obj6 = new Task(6, "Cooking");
		 Task obj7 = new Task(7, "Dancing");

		 task.add(obj1);
		 task.add(obj2);
		 task.add(obj3);
		 task.add(obj4);
		 task.add(obj5);
		 task.add(obj6);
		 task.add(obj7);
		 
		
	}

	@Override
	public boolean setTask(Task t) {
		return task.add(t);
	}

	@Override
	public boolean deleteTaskById(int id) {
		Iterator<Task> iterator = task.iterator();
			while(iterator.hasNext()) {
				Task t = iterator.next();
				
				if (t.getTaskId() == id) {
					iterator.remove();
					return true;
				}
		}
					
			
		return false;
	}

	@Override
	public Task findByTaskId(int id) {
		for(Task t:task) {
			if (t.getTaskId() == id) {
				return t;
			}
		}
		return null;
	}

	@Override
	public HashSet<Task> getAllTask() {
		return task;
	}

}
