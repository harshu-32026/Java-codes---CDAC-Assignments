package service;

import java.util.ArrayList;
import model.Task;

public interface TaskService {

    void addTask(Task task);

    void removeTask(int id);

    void markCompleted(int id);

    ArrayList<Task> displayPendingTasks();

    ArrayList<Task> getAllTasks();
}