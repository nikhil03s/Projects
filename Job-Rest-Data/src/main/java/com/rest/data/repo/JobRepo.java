package com.rest.data.repo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rest.data.model.Job;


@Repository
public interface JobRepo extends JpaRepository<Job, Integer> {

}
