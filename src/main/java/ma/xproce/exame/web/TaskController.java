package ma.xproce.exame.web;

import ma.xproce.exame.service.ITaskCreationService;
import ma.xproce.exame.service.TaskCreationServiceImpl;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class TaskController {
    @PostMapping("tasks/create")
    public String createTask(@RequestParam("title") String title,
                             @RequestParam("username") String username) {
            iTaskCreationService.createTask(title, username);
            return "redirect:/success";
        }

    }

}
