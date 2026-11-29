package service;

import java.util.ArrayList;

import dao.TaskDao;
import dao.TaskDaoImpl;
import model.Task;

public class TaskServiceImpl implements TaskService {

    TaskDao dao;

    public TaskServiceImpl() {
        dao = new TaskDaoImpl();
    }

    @Override
    public void addTask(Task task) {
        dao.addTask(task);
    }

    @Override
    public void removeTask(int id) {
        dao.removeTask(id);
    }

    @Override
    public void markCompleted(int id) {

        for (Task t : dao.getAllTasks()) {

            if (t.getTaskId() == id) {
                t.setCompleted(true);
                return;
            }
        }
    }

    @Override
    public ArrayList<Task> displayPendingTasks() {

        ArrayList<Task> pending =
                new ArrayList<>();

        for (Task t : dao.getAllTasks()) {

            if (!t.isCompleted()) {
                pending.add(t);
            }
        }

        return pending;
    }

    @Override
    public ArrayList<Task> getAllTasks() {
        return dao.getAllTasks();
    }
}
