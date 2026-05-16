package com.example.todo.controller;
import com.example.todo.model.Task;
import com.example.todo.repository.TaskRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class TaskController {

    private final TaskRepository repo;

    public TaskController(TaskRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/")
    public String index(Model model) {
        // Main page with all tasks
        model.addAttribute("tasks", repo.findAll());
        model.addAttribute("task", new Task());
        model.addAttribute("statuses", Task.Status.values());
        return "index";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute Task task) {
        // Create new task
        repo.save(task);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        // Delete task
        repo.deleteById(id);
        return "redirect:/";
    }

    @GetMapping("/status/{id}/{status}")
    public String updateStatus(@PathVariable Long id,
        // Update task status
                               @PathVariable Task.Status status) {

        Task task = repo.findById(id).orElseThrow();
        task.setStatus(status);
        repo.save(task);

        return "redirect:/";
    }

    @GetMapping("/task/{id}")
    public String taskDetails(@PathVariable Long id, Model model) {
        // Task details page

        Task task = repo.findById(id).orElseThrow();

        model.addAttribute("task", task);
        model.addAttribute("statuses", Task.Status.values());

        return "taskdts";
    }

    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Long id, Model model) {
        // Edit task page

        Task task = repo.findById(id).orElseThrow();

        model.addAttribute("task", task);
        model.addAttribute("statuses", Task.Status.values());

        return "taskedit";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id,
                         @ModelAttribute Task formTask) {
        // Save edited task

        Task task = repo.findById(id).orElseThrow();

        task.setTitle(formTask.getTitle());
        task.setDescription(formTask.getDescription());
        task.setDeadline(formTask.getDeadline());
        task.setStatus(formTask.getStatus());

        repo.save(task);

        return "redirect:/task/" + id;
    }
}
