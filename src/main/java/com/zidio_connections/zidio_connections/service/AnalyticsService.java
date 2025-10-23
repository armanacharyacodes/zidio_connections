package com.zidio_connections.zidio_connections.service;

import com.zidio_connections.zidio_connections.dto.ApplicationStatusDTO;
import com.zidio_connections.zidio_connections.dto.CourseStatusDTO;
import com.zidio_connections.zidio_connections.dto.JobStatusDTO;
import com.zidio_connections.zidio_connections.dto.SubscriptionStatusDTO;
import com.zidio_connections.zidio_connections.dto.UserStatusDTO;
import com.zidio_connections.zidio_connections.enums.ApplicationStatus;
import com.zidio_connections.zidio_connections.enums.JobType;
import com.zidio_connections.zidio_connections.enums.Role;
import com.zidio_connections.zidio_connections.repository.ApplicationRepository;
import com.zidio_connections.zidio_connections.repository.CourseRepository;
import com.zidio_connections.zidio_connections.repository.JobPostRepository;
import com.zidio_connections.zidio_connections.repository.PaymentRepository;
import com.zidio_connections.zidio_connections.repository.SubscriptionRepository;
import com.zidio_connections.zidio_connections.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AnalyticsService {

    private final UserRepository userRepository;
    private final JobPostRepository jobPostRepository;
    private final ApplicationRepository applicationRepository;
    private final CourseRepository courseRepository;
    private final PaymentRepository paymentRepository;
    private final SubscriptionRepository subscriptionRepository;

    public UserStatusDTO fetchUserStatus() {
        return new UserStatusDTO(
                userRepository.countByRole(Role.ROLE_APPLIER),
                userRepository.countByRole(Role.ROLE_RECRUITER),
                jobPostRepository.count(),
                applicationRepository.count(),
                userRepository.countByRoleAndActive(Role.ROLE_APPLIER, false)
                        + userRepository.countByRoleAndActive(Role.ROLE_RECRUITER, false)
        );
    }

    public JobStatusDTO fetchJobStatus() {
        return new JobStatusDTO(
                jobPostRepository.count(),
                jobPostRepository.countByJobType(JobType.INTERNSHIP),
                jobPostRepository.countByJobType(JobType.FULL_TIME),
                jobPostRepository.countByJobType(JobType.CONTRACTUAL),
                jobPostRepository.countByJobType(JobType.PART_TIME),
                jobPostRepository.countByJobType(JobType.FREELANCE)
        );
    }

    public ApplicationStatusDTO fetchApplicationStatus() {
        return new ApplicationStatusDTO(
                applicationRepository.countByStatus(ApplicationStatus.PENDING),
                applicationRepository.countByStatus(ApplicationStatus.SHORTLISTED),
                applicationRepository.countByStatus(ApplicationStatus.REJECTED)
        );
    }

    public CourseStatusDTO fetchCourseStatusDTO() {
        long active = courseRepository.countByActiveTrue();
        long total = courseRepository.count();
        long inactive = total - active;

        return CourseStatusDTO.builder()
                .activeCourse((int) active)
                .inactiveCourse((int) inactive)
                .totalCourse((int) total)
                .build();
    }

    public SubscriptionStatusDTO fetchSubscriptionStatus() {
        long totalPayments = paymentRepository.count();
        Long paidUsers = paymentRepository.countDistinctUserId();
        Long activePlans = subscriptionRepository.countByActiveTrue();
        Double totalRevenue = paymentRepository.sumAmount() == null ? 0.0 : paymentRepository.sumAmount();

        double avg = (paidUsers == 0) ? 0.0 : totalRevenue / paidUsers;

        return SubscriptionStatusDTO.builder()
                .totalPayments((int) totalPayments)
                .paidUsers(paidUsers.intValue())
                .activePlans(activePlans.intValue())
                .totalRevenue(totalRevenue)
                .averageRevenuePerUSer(avg)
                .build();
    }

}