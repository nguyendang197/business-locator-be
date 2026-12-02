package com.spring.business_locator_be.controllers;

import com.spring.business_locator_be.services.TaskService;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TaskController {
    public TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }
}
