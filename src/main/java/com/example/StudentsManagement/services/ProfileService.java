package com.example.StudentsManagement.services;

import com.example.StudentsManagement.data.ProfileRepository;
import com.example.StudentsManagement.dtos.StudentDto;
import com.example.StudentsManagement.models.Profile;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(propagation = Propagation.REQUIRES_NEW)
public class ProfileService {
    @Autowired
    private ProfileRepository profileRepository;

    public Profile createNewProfile(StudentDto studentDto){
        Profile profile= new Profile();
        profile.setStudentName(studentDto.getName());

        if(studentDto.getName().equals("Fraud")) throw new RuntimeException("This user is not allowed");

       return  profileRepository.save(profile);
    }
}
