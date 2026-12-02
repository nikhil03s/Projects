package com.project.JobApp.repo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.project.JobApp.model.JobPost;
@Repository
public class JobRepo {

	List<JobPost> jobs = new ArrayList<>(Arrays.asList(
		    new JobPost(1, "Java Developer", "Need good experience in Core Java and JEE", 2,
		                Arrays.asList("Core Java", "J2EE", "Spring Boot", "Hibernate")),

		    new JobPost(2, "Frontend Developer", "Experience in building web UI", 3,
		                Arrays.asList("HTML", "CSS", "JavaScript", "React")),

		    new JobPost(3, "Data Scientist", "Python and ML experience required", 4,
		                Arrays.asList("Python", "Machine Learning", "TensorFlow"))
		));
	
	public List<JobPost> getAllJobs()
	{
		return jobs;
	}
	
	public void addJob(JobPost jobPost) {
		jobs.add(jobPost);
		System.out.println(jobs);
	}
}
