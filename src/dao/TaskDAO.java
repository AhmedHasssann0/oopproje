package dao;

import Database.Database;
import entity.Task;

public class TaskDAO {

    private Database db;

    public TaskDAO(Database db) {
        this.db = db;
    }

    public void addTask(Task task) {
        db.addTask(task);
    }

    public Task getTaskById(String id) {
        for (Task t : db.getTasks()) {
            if (t.getId().equals(id)) return t;
        }
        return null;
    }

    public void updateTask(Task task) {
        for (int i = 0; i < db.getTasks().size(); i++) {
            if (db.getTasks().get(i).getId().equals(task.getId())) {
                db.getTasks().set(i, task);
                return;
            }
        }
    }
}