package service;

import dao.SprintDAO;
import dao.TaskDAO;
import entity.Sprint;
import entity.Task;
import entity.User;

import java.util.Date;

public class SprintService {

    private SprintDAO sprintDAO;
    private TaskDAO taskDAO;

    public SprintService(SprintDAO sprintDAO, TaskDAO taskDAO) {
        this.sprintDAO = sprintDAO;
        this.taskDAO = taskDAO;
    }

    public Sprint createSprint(Date start, Date end, String objective) {
        Sprint sprint = new Sprint(start, end, objective);
        sprintDAO.addSprint(sprint);

        System.out.println("Sprint created: " + objective);
        return sprint;
    }

    public boolean addTaskToSprint(String taskId, Sprint sprint) {
        Task task = taskDAO.getTaskById(taskId);

        if (task == null) {
            System.out.println("Task not found.");
            return false;
        }

        sprint.addWorkItem(task);
        sprintDAO.updateSprint(sprint);

        System.out.println("Task added to sprint: " + task.getTitle());
        return true;
    }

    public void assignTeamMemberToSprint(User user, Sprint sprint) {
        sprint.assignTeam(user);
        sprintDAO.updateSprint(sprint);
    }
}