package com.aneesh.graphql;

import java.util.List;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

@Controller
public class StudentGraphqlController {

    private final StudentRepository studentRepository;

    public StudentGraphqlController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @QueryMapping
    public List<Student> students() {
        return studentRepository.findAll();
    }

    @QueryMapping
    public Student studentById(@Argument Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    @MutationMapping
    public Student createStudent(@Argument String name, @Argument int age) {
        return studentRepository.save(new Student(name, age));
    }

    @MutationMapping
    public Student updateStudent(@Argument Long id, @Argument String name,
                                 @Argument Integer age) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found: " + id));
        if (name != null) {
            student.setName(name);
        }
        if (age != null) {
            student.setAge(age);
        }
        return studentRepository.save(student);
    }

    @MutationMapping
    public boolean deleteStudent(@Argument Long id) {
        if (!studentRepository.existsById(id)) {
            return false;
        }
        studentRepository.deleteById(id);
        return true;
    }
}
