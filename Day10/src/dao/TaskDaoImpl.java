package dao;

import java.util.ArrayList;
import model.Task;

public class TaskDaoImpl implements TaskDao {

    ArrayList<Task> tasks = new ArrayList<>();

    public TaskDaoImpl() {

        tasks.add(new Task(101, "Java Assignment"));
        tasks.add(new Task(102, "Prepare Presentation"));
        tasks.add(new Task(103, "Complete Project"));
        tasks.add(new Task(104, "Submit Report"));

        // Mark one task as completed
        tasks.get(1).setCompleted(true);
    }

    @Override
    public void addTask(Task task) {
        tasks.add(task);
    }

    @Override
    public void removeTask(int id) {

        for (int i = 0; i < tasks.size(); i++) {

            if (tasks.get(i).getTaskId() == id) {
                tasks.remove(i);
                return;
            }
        }
    }

    @Override
    public ArrayList<Task> getAllTasks() {
        return tasks;
    }
}