package fr.tlefort.todoapp.controller;

import fr.tlefort.todoapp.model.Task;
import fr.tlefort.todoapp.model.User;
import fr.tlefort.todoapp.repository.TaskRepository;
import fr.tlefort.todoapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private UserRepository userRepository;

    // liste tâches
    @GetMapping
    public String listTasks(Model model) {
        model.addAttribute("tasks", taskRepository.findAll());
        return "tasks/list";
    }

    // formulaire de création
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("task", new Task());
        model.addAttribute("users", userRepository.findAll()); // pour le select
        return "tasks/create";
    }

    // envoyer du formulaire
    @PostMapping
    public String createTask(@ModelAttribute Task task) {
        taskRepository.save(task);
        return "redirect:/tasks";
    }

    // formulaire avec données
    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Task task = taskRepository.findById(id).orElseThrow();
        model.addAttribute("task", task);
        model.addAttribute("users", userRepository.findAll()); // pour <select>
        return "tasks/edit";
    }

    // enregistrer modfis
    @PostMapping("/{id}/edit")
    public String updateTask(@PathVariable Long id, @ModelAttribute Task task) {
        Task existingTask = taskRepository.findById(id).orElseThrow();
        existingTask.setDescription(task.getDescription());
        existingTask.setUser(task.getUser());
        taskRepository.save(existingTask);
        return "redirect:/tasks";
    }

    // supprimer task
    @PostMapping("/{id}/delete")
    public String deleteTask(@PathVariable Long id) {
        taskRepository.deleteById(id);
        return "redirect:/tasks";
    }

    // détail d'une tâche
    @GetMapping("/{id}")
    public String getTask(@PathVariable Long id, Model model) {
        Task task = taskRepository.findById(id).orElse(null);
        model.addAttribute("task", task);
        return "tasks/detail";
    }
}
