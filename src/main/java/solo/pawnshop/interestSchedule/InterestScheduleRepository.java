package solo.pawnshop.interestSchedule;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InterestScheduleRepository extends JpaRepository<InterestSchedule, Long> {

    List<InterestSchedule> findAllByLoan_LoanIdOrderByDueDateAsc(
            Long loanId
    );

}
