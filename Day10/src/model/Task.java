package model;

public class Task {

    private int taskId;
    private String taskName;
    private boolean completed;

    public Task(int taskId, String taskName) {
        this.taskId = taskId;
        this.taskName = taskName;
        this.completed = false;
    }

    public int getTaskId() {
        return taskId;
    }

    public String getTaskName() {
        return taskName;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    @Override
    public String toString() {
        return "Task ID : " + taskId +
               " Task Name : " + taskName +
               " Status : " +
               (completed ? "Completed" : "Pending");
    }
}