package dao;

import Database.Database;
import entity.Sprint;

public class SprintDAO {

    private Database db;

    public SprintDAO(Database db) {
        this.db = db;
    }

    public void addSprint(Sprint sprint) {
        db.addSprint(sprint);
    }

    public Sprint getSprintByObjective(String objective) {
        for (Sprint s : db.getSprints()) {
            if (s.getObjective().equalsIgnoreCase(objective)) return s;
        }
        return null;
    }

    public void updateSprint(Sprint sprint) {
        for (int i = 0; i < db.getSprints().size(); i++) {
            if (db.getSprints().get(i).getObjective().equalsIgnoreCase(sprint.getObjective())) {
                db.getSprints().set(i, sprint);
                return;
            }
        }
    }
}