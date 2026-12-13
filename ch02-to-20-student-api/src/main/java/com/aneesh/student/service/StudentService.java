package com.aneesh.student.service;

import java.util.List;

import com.aneesh.student.exception.StudentNotFoundException;
import com.aneesh.student.model.Student;
import com.aneesh.student.model.StudentRequest;
import com.aneesh.student.repository.StudentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class StudentService {

    private static final Logger log = LoggerFactory.getLogger(StudentService.class);

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    public Page<Student> findAll(Pageable pageable) {
        return studentRepository.findAll(pageable);
    }

    @Cacheable(value = "students", key = "#id")
    public Student findById(Long id) {
        log.debug("Loading student {} from the database", id);
        return studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    @Transactional
    public Student create(StudentRequest request) {
        Student student = new Student(request.name(), request.email(), request.department());
        Student saved = studentRepository.save(student);
        log.info("Created student {}", saved.getId());
        return saved;
    }

    @Transactional
    @CachePut(value = "students", key = "#id")
    public Student update(Long id, StudentRequest request) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
        student.setName(request.name());
        student.setEmail(request.email());
        student.setDepartment(request.department());
        return student;
    }

    @Transactional
    @CacheEvict(value = "students", key = "#id")
    public void delete(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new StudentNotFoundException(id);
        }
        studentRepository.deleteById(id);
    }
}
