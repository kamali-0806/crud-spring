package kam;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class EntyDao {

    private final JdbcTemplate jdbc;

    public EntyDao(JdbcTemplate jdbc) {

        this.jdbc = jdbc;
    }

    private final RowMapper<Enty> rowMapper = (rs, rowNum) -> {
        Enty e = new Enty();
        e.setId(rs.getLong("id"));
        e.setName(rs.getString("name"));
        e.setGender(rs.getString("gender"));
        return e;
    };

    // Insert
    public int save(Enty enty) {
        return jdbc.update("INSERT INTO enty(name, gender) VALUES (?, ?)",
                enty.getName(), enty.getGender());
    }

    // Fetch all
    public List<Enty> findAll() {

        return jdbc.query("SELECT * FROM enty", rowMapper);
    }

    // Fetch by id
    public Enty findById(Long id) {
        return jdbc.queryForObject("SELECT * FROM enty WHERE id = ?", rowMapper, id);
    }

    // Fetch name
    public List<Enty> findByName(String name) {
        return jdbc.query("SELECT * FROM enty WHERE name = ?", rowMapper, name);
    }

    // Fetch by gender
    public List<Enty> findByGender(String gender) {
        return jdbc.query("SELECT * FROM enty WHERE gender = ?", rowMapper, gender);
    }

    public int update(Enty enty) {
        return jdbc.update("UPDATE enty SET name = ?, gender = ? WHERE id = ?",
                enty.getName(), enty.getGender(), enty.getId());
    }


    public int delete(Long id) {
        return jdbc.update("DELETE FROM enty WHERE id = ?", id);
    }


}