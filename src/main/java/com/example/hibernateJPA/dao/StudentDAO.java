package com.example.hibernateJPA.dao;

import com.example.hibernateJPA.entity.Student;

import java.util.List;

public interface StudentDAO {

    void save(Student student);

    Student findById(Integer id);

    List<Student> findAll();

    List<Student> orderBy(String field);

    void update(Student student);

    void deleteByLastName(String lastName);

    void delete(int studentId);
}
