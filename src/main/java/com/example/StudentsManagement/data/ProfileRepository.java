package com.example.StudentsManagement.data;

import com.example.StudentsManagement.models.Profile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfileRepository extends JpaRepository<Profile,Long> {
}
