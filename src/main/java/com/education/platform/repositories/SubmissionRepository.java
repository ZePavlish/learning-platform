package com.education.platform.repositories;

import com.education.platform.entities.Assignment;
import com.education.platform.entities.Submission;
import com.education.platform.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SubmissionRepository extends JpaRepository<Submission, Long> {
    List<Submission> findByAssignment(Assignment assignment);
    List<Submission> findByStudent(User student);
    Optional<Submission> findByAssignmentAndStudent(Assignment assignment, User student);
    boolean existsByAssignmentAndStudent(Assignment assignment, User student);
}