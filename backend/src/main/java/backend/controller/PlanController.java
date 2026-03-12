package backend.controller;

import backend.Repository.PlanRepository;
import backend.model.Plan;
import java.util.List;
import org.springframework.web.bind.annotation.*;

/**
 *
 * @author cri
 */
@RestController
@RequestMapping("/api/planes")
@CrossOrigin("*")
public class PlanController {
    
    private final PlanRepository repository;

    public PlanController(PlanRepository repository) {
        this.repository = repository;
    }
    
    @GetMapping
    public List<Plan> getPlanes() {
        return repository.findAll();
    }
    
}
