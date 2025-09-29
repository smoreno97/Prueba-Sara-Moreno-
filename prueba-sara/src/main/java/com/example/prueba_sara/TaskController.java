package com.example.prueba_sara;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;

//controlador REST 
@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "http://localhost:4200") //permitir peticiones desde Angular
public class TaskController {

    private final TaskRepository repository;

    public TaskController(TaskRepository repository) {
        this.repository = repository;
    }

    // GET /api/tasks?status=all|pending|done
    @GetMapping
    public List<Task> list(@RequestParam(defaultValue = "all") String status) {
        if (!status.equals("all") && !status.equals("pending") && !status.equals("done")) {
            status = "all";
        }
        return repository.findByStatus(status);
    }

    // POST /api/tasks
    @PostMapping
    public ResponseEntity<Task> create(@Valid @RequestBody Task input) {
        Task toSave = new Task();
        toSave.setTitulo(input.getTitulo());
        toSave.setFechaLimit(input.getFechaLimit());
        toSave.setDone(false);

        Task saved = repository.save(toSave);

        return ResponseEntity.created(URI.create("/api/tasks/" + saved.getId())).body(saved);
    }
}