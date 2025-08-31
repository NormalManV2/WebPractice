package normalmanv2.webpractice;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.HashMap;
import java.util.Map;

@Service
public class TodoService {
    private final Map<Integer, String> todos = new HashMap<>();
    private int idCounter = 1;

    public String add(String task) {
        this.todos.put(this.idCounter, task);
        return "Added " + idCounter++;
    }

    public String delete(@PathVariable int id) {
        this.todos.remove(id);
        return "Deleted " + id;
    }

    public Map<Integer, String> all() { return this.todos; }
}
