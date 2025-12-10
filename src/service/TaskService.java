package service;

import dao.TaskDAO;
import entity.Task;

public class TaskService {

    private TaskDAO taskDAO;

    public TaskService(TaskDAO taskDAO) {
        this.taskDAO = taskDAO;
    }

    public boolean changeTaskStatus(String taskId, String newStatus) {
        Task task = taskDAO.getTaskById(taskId);

        if (task == null) {
            System.out.println("Task not found.");
            return false;
        }

        task.updateStatus(newStatus);
        taskDAO.updateTask(task);
        System.out.println("Task " + task.getTitle() + " updated to status: " + newStatus);

        return true;
    }
}