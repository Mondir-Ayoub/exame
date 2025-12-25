package ma.xproce.exame.service;

import ma.xproce.exame.dao.entities.Task;

public interface ITaskCreationService {
    void createTask(String taskTitle, String userName);

}

