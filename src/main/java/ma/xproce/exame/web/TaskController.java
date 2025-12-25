package ma.xproce.exame.web;

import ma.xproce.exame.service.ITaskCreationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class TaskController {

    private final ITaskCreationService taskCreationService;

    @Autowired
    public TaskController(ITaskCreationService taskCreationService) {
        this.taskCreationService = taskCreationService;
    }

    @PostMapping("tasks/create")
    public String createTask(@RequestParam("title") String title,
                             @RequestParam("username") String username) {
            taskCreationService.createTask(title, username);
            return "redirect:/success";
        }

    }


