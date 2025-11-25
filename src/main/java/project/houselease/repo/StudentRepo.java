package project.houselease.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import project.houselease.dto.StudentDto;

@Repository
public interface StudentRepo extends JpaRepository<StudentDto, Integer> {
}
