package onlinevotingsystem.controller;

import onlinevotingsystem.entity.Candidate;
import onlinevotingsystem.entity.User;
import onlinevotingsystem.repository.CandidateRepository;
import onlinevotingsystem.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/candidates")
public class CandidateController {

    private final CandidateRepository candidateRepo;
    private final UserRepository userRepo;

    public CandidateController(CandidateRepository candidateRepo,
                                UserRepository userRepo) {
        this.candidateRepo = candidateRepo;
        this.userRepo = userRepo;
    }

    // Get all candidates
    @GetMapping("/all")
    public List<Candidate> getAll() {
        return candidateRepo.findAll();
    }

    // Cast a vote
    @PostMapping("/vote")
    public ResponseEntity<String> castVote(
            @RequestParam Long userId,
            @RequestParam Long candidateId) {

        Optional<User> userOpt = userRepo.findById(userId);
        if (userOpt.isEmpty()) {
            return ResponseEntity.badRequest().body("User not found!");
        }

        User user = userOpt.get();

        if (user.isHasVoted()) {
            return ResponseEntity.badRequest().body("Already voted!");
        }

        Optional<Candidate> candidateOpt = candidateRepo.findById(candidateId);
        if (candidateOpt.isEmpty()) {
            return ResponseEntity.badRequest().body("Candidate not found!");
        }

        Candidate candidate = candidateOpt.get();

        // ✅ Using correct method names from Candidate.java
        candidate.setVoteCount(candidate.getVoteCount() + 1);
        candidateRepo.save(candidate);

        user.setHasVoted(true);
        userRepo.save(user);

        return ResponseEntity.ok("Vote cast successfully for "
                + candidate.getName() + "!");
    }

    // Get results sorted by votes
    @GetMapping("/results")
    public List<Candidate> getResults() {
        return candidateRepo.findAll()
                .stream()
                .sorted((a, b) -> b.getVoteCount() - a.getVoteCount())
                .collect(Collectors.toList());
    }
}