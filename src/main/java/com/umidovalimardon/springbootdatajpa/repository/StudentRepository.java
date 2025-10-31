package com.umidovalimardon.springbootdatajpa.repository;

import com.umidovalimardon.springbootdatajpa.entity.Student;
import org.springframework.data.repository.CrudRepository;

public class StudentRepository implements CrudRepository<Student,Integer> {
}
