
package com.example.gift.controllers;

import com.example.gift.model.JobPost;
import com.example.gift.Repo.JobRepo;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/jobs")
@CrossOrigin(origins = "*")
public class JobController {

    private final JobRepo jobRepo;

    public JobController(JobRepo jobRepo) {
        this.jobRepo = jobRepo;
    }

    // Get all jobs
    @GetMapping
    public List<JobPost> getAllJobs() {
        return jobRepo.findAll();
    }

    // Get job by ID
    @GetMapping("/{id}")
    public Optional<JobPost> getJobById(@PathVariable int id) {
        return jobRepo.findById(id);
    }

    // Add a new job
    @PostMapping
    public JobPost addJob(@RequestBody JobPost jobPost) {
        return jobRepo.save(jobPost);
    }

    // Update an existing job
    @PutMapping("/{id}")
    public JobPost updateJob(
            @PathVariable int id,
            @RequestBody JobPost updatedJob) {

        JobPost existingJob = jobRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        existingJob.setPostProfile(updatedJob.getPostProfile());
        existingJob.setPostDesc(updatedJob.getPostDesc());
        existingJob.setReqExperience(updatedJob.getReqExperience());
        existingJob.setPostTechStack(updatedJob.getPostTechStack());

        return jobRepo.save(existingJob);
    }

    // Delete a job
    @DeleteMapping("/{id}")
    public String deleteJob(@PathVariable int id) {

        if (!jobRepo.existsById(id)) {
            return "Job not found";
        }

        jobRepo.deleteById(id);
        return "Job deleted successfully";
    }
}
