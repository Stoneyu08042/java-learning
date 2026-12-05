package org.example.studentapi.student;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class StudentRepository {
    private static final String FIND_ALL_SQL = """
            SELECT id, name, class_name, java_score, created_at
            FROM students
            ORDER BY java_score DESC
            """;

    private static final String FIND_BY_ID_SQL = """
            SELECT id, name, class_name, java_score, created_at
            FROM students
            WHERE id = ?
            """;

    private final JdbcTemplate jdbcTemplate;

    private final RowMapper<Student> studentRowMapper =
            (resultSet, rowNum) -> new Student(
                    resultSet.getLong("id"),
                    resultSet.getString("name"),
                    resultSet.getString("class_name"),
                    resultSet.getDouble("java_score"),
                    resultSet.getString("created_at")
            );

    public StudentRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Student> findAll() {
        return jdbcTemplate.query(
                FIND_ALL_SQL,
                studentRowMapper
        );
    }

    public Student findById(long id) {
        List<Student> students = jdbcTemplate.query(
                FIND_BY_ID_SQL,
                studentRowMapper,
                id
        );

        return students.isEmpty() ? null : students.get(0);
    }
}
