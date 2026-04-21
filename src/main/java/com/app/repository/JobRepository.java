package com.app.repository;

import com.app.entity.JobForm;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository extends JpaRepository<JobForm, Long> {
}
