package dao;

import java.util.ArrayList;
import model.Task;

public interface TaskDao {

    void addTask(Task task);

    void removeTask(int id);

    ArrayList<Task> getAllTasks();
}