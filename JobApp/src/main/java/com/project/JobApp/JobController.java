package com.project.JobApp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.project.JobApp.model.JobPost;
import com.project.JobApp.service.JobService;

@Controller
public class JobController {
	@Autowired
	private JobService service;

	@RequestMapping({"/","home"})
	public String home()
	{
		return "home";
	}
	
	
	@GetMapping("/addjob")
	public String addJob() {
		return "addjob";
	}
	@PostMapping("/handleForm")
	public String handleForm(JobPost jobPost) {
		service.addJob(jobPost);
		return "success";
	}
	
	@GetMapping("/viewalljobs")
	public String viewall(Model m)
	{
		List<JobPost> jobPosts=service.getAllJobs();
		m.addAttribute("jobPosts", jobPosts);
		return "viewalljobs";
	}
	
}
