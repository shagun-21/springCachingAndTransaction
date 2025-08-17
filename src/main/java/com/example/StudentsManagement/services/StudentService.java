package com.example.StudentsManagement.services;

import com.example.StudentsManagement.data.StudentRepository;
import com.example.StudentsManagement.dtos.StudentDto;
import com.example.StudentsManagement.models.Student;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class StudentService {

    @Autowired
    private ProfileService profileService;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private ModelMapper modelMapper;

    public List<Student> getAllStudents(){
        return studentRepository.findAll();
    }

    @CachePut(cacheNames = "students",key = "#result.id")
    public Student createNewStudent(StudentDto studentDto){
        Student stu=modelMapper.map(studentDto, Student.class);
        Student save = studentRepository.save(stu);
        profileService.createNewProfile(studentDto);

        return modelMapper.map(save, Student.class);
    }

    @Cacheable(cacheNames = "students",key = "#id")
    public Student getStudentById(Long id){
        return studentRepository.findById(id).orElse(null);
    }

    @CachePut(cacheNames = "students",key = "#id")
    public Student updateStudent(Long id, StudentDto dto){
        Student stu= studentRepository.findById(id).orElse(null);
        stu.setName(dto.getName());
        return studentRepository.save(stu);
    }

    @CacheEvict(cacheNames = "students",key = "#id")
    public void deleteStudent(Long id){
        studentRepository.deleteById(id);
    }
}
