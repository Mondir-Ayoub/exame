package ma.xproce.exame.service;

import ma.xproce.exame.dao.entities.Task;
import ma.xproce.exame.dao.entities.User;
import ma.xproce.exame.dao.repositories.taskRepository;
import ma.xproce.exame.dao.repositories.userRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service

public class TaskCreationServiceImpl implements ITaskCreationService {

    private final userRepository userRepository;
    private final taskRepository taskRepository;


    public TaskCreationServiceImpl(userRepository userRepository, taskRepository taskRepository) {
        this.userRepository = userRepository;
        this.taskRepository = taskRepository;
    }

    @Override
    public  void createTask(String taskTitle, String userName) {
        User user = userRepository.findByUsername(userName);
        if (user != null) {
            Task task = new Task();
            task.setTitle(taskTitle);
            task.setUser(user);
            taskRepository.save(task);

        } else {
            throw new IllegalArgumentException("User not found: " + userName);
        }


    }
}
