
package com.jobagent.service;

import com.jobagent.entity.Job;
import com.jobagent.repository.JobRepository;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class JobService {

    private final JobRepository jobRepository;

    private static final Set<String> SUPPORTED_COMPANIES = Set.of(
            "Infosys",
            "TCS",
            "Wipro",
            "Accenture",
            "Amazon",
            "Microsoft"
    );

    public JobService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    public List<Job> getAllJobs() {
        return jobRepository.findByActiveTrue();
    }

    public List<Job> getJobsByCompany(String companyName) {
        validateCompany(companyName);

        return jobRepository
                .findByCompanyNameContainingIgnoreCaseAndActiveTrue(
                        companyName.trim()
                );
    }

    public List<Job> getJobsBySource(String source) {
        validateCompany(source);

        return jobRepository
                .findBySourcePortalIgnoreCaseAndActiveTrue(source.trim());
    }

    public Optional<Job> getJobById(Long id) {
        return jobRepository.findById(id)
                .filter(Job::isActive);
    }

    public List<Job> searchByTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Job title is required");
        }

        return jobRepository
                .findByTitleContainingIgnoreCaseAndActiveTrue(title.trim());
    }

    public List<Job> searchByCompany(String company) {
        if (company == null || company.isBlank()) {
            throw new IllegalArgumentException("Company name is required");
        }

        return jobRepository
                .findByCompanyNameContainingIgnoreCaseAndActiveTrue(
                        company.trim()
                );
    }

    public List<Job> searchByLocation(String location) {
        if (location == null || location.isBlank()) {
            throw new IllegalArgumentException("Location is required");
        }

        return jobRepository
                .findByLocationContainingIgnoreCaseAndActiveTrue(
                        location.trim()
                );
    }

    private void validateCompany(String company) {
        if (company == null || company.isBlank()) {
            throw new IllegalArgumentException(
                    "Company name is required"
            );
        }

        boolean supported = SUPPORTED_COMPANIES.stream()
                .anyMatch(name ->
                        name.equalsIgnoreCase(company.trim())
                );

        if (!supported) {
            throw new IllegalArgumentException(
                    "Unsupported company. Supported companies: "
                            + String.join(", ", SUPPORTED_COMPANIES)
            );
        }
    }

    public Job saveJob(Job job) {

        if (job == null) {
            throw new IllegalArgumentException("Job details are required");
        }

        if (job.getTitle() == null || job.getTitle().isBlank()) {
            throw new IllegalArgumentException("Job title is required");
        }

        if (job.getCompanyName() == null ||
                job.getCompanyName().isBlank()) {
            throw new IllegalArgumentException("Company name is required");
        }

        if (job.getJobUrl() == null || job.getJobUrl().isBlank()) {
            throw new IllegalArgumentException(
                    "Original job application URL is required"
            );
        }

        validateCompany(job.getCompanyName());

        String companyName = SUPPORTED_COMPANIES.stream()
                .filter(name -> name.equalsIgnoreCase(
                        job.getCompanyName().trim()
                ))
                .findFirst()
                .orElseThrow();

        job.setCompanyName(companyName);

        if (!isOfficialJobUrl(companyName, job.getJobUrl())) {
            throw new IllegalArgumentException(
                    "Job URL must belong to the official company career website"
            );
        }

        if (job.getExternalJobId() != null &&
                !job.getExternalJobId().isBlank()) {

            boolean duplicate = jobRepository
                    .findByExternalJobId(job.getExternalJobId().trim())
                    .filter(Job::isActive)
                    .isPresent();

            if (duplicate) {
                throw new IllegalArgumentException(
                        "This vacancy already exists"
                );
            }
        }

        boolean duplicateUrl = jobRepository
                .findByJobUrl(job.getJobUrl().trim())
                .filter(Job::isActive)
                .isPresent();

        if (duplicateUrl) {
            throw new IllegalArgumentException(
                    "A vacancy with this application URL already exists"
            );
        }

        job.setJobUrl(job.getJobUrl().trim());
        job.setSourcePortal(companyName);
        job.setActive(true);

        return jobRepository.save(job);
    }

    private boolean isOfficialJobUrl(String company, String jobUrl) {

        try {
            URI uri = URI.create(jobUrl.trim());

            if (!"https".equalsIgnoreCase(uri.getScheme())) {
                return false;
            }

            if (uri.getUserInfo() != null || uri.getPort() != -1) {
                return false;
            }

            String host = uri.getHost();

            if (host == null) {
                return false;
            }

            host = host.toLowerCase();

            String allowedDomain;

            switch (company.toLowerCase()) {
                case "infosys":
                    allowedDomain = "infosys.com";
                    break;
                case "tcs":
                    allowedDomain = "tcs.com";
                    break;
                case "wipro":
                    allowedDomain = "wipro.com";
                    break;
                case "accenture":
                    allowedDomain = "accenture.com";
                    break;
                case "amazon":
                    allowedDomain = "amazon.jobs";
                    break;
                case "microsoft":
                    allowedDomain = "microsoft.com";
                    break;
                default:
                    return false;
            }

            return host.equals(allowedDomain)
                    || host.endsWith("." + allowedDomain);

        } catch (IllegalArgumentException exception) {
            return false;
        }
    }

    public boolean deactivateJob(Long id) {

        Optional<Job> optionalJob = jobRepository.findById(id);

        if (optionalJob.isEmpty()) {
            return false;
        }

        Job job = optionalJob.get();
        job.setActive(false);

        jobRepository.save(job);

        return true;
    }
}
