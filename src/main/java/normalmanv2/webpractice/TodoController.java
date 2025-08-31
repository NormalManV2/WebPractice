package normalmanv2.webpractice;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/todos")
public class TodoController {
    private final TodoService service;

    public TodoController(TodoService todoService) {
        this.service = todoService;
    }

    @PostMapping
    public String add(@RequestBody String task) { return this.service.add(task); }

    @GetMapping
    public Map<Integer, String> getTodos() {
        return this.service.all();
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        return this.service.delete(id);
    }
}
