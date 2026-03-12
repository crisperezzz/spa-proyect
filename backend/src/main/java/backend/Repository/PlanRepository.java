package backend.Repository;

import backend.model.Plan;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author cri
 */
public interface PlanRepository extends JpaRepository<Plan, Long>{
    
}
