package kam;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/book")
public class BookController {

    private final EntyDao dao;

    public BookController(EntyDao dao) {
        this.dao = dao;
    }

    @PostMapping
    public String createData(@Valid @RequestBody Enty enty) {
        int rows = dao.save(enty);
        return rows > 0 ? "Record inserted successfully" : "Insert failed";
    }

    @GetMapping
    public List<Enty> getAll() {
        return dao.findAll();
    }

    @GetMapping("/{id}")
    public Enty getById(@PathVariable Long id) {
        return dao.findById(id);
    }

    @GetMapping("/name/{name}")
    public List<Enty> getByName(@PathVariable String name) {
        return dao.findByName(name);
    }

    @GetMapping("/gender/{gender}")
    public List<Enty> getByGender(@PathVariable String gender) {
        return dao.findByGender(gender);
    }
    @PutMapping("/{id}")
    public String updateData(@PathVariable Long id, @Valid @RequestBody Enty enty) {
        enty.setId(id); // ensure the ID is set
        int rows = dao.update(enty);
        return rows > 0 ? "Record updated successfully" : "Update failed";
    }
    @DeleteMapping("/{id}")
    public String deleteData(@PathVariable Long id) {
        int rows = dao.delete(id);
        return rows > 0 ? "Record deleted successfully" : "Delete failed";
    }

}