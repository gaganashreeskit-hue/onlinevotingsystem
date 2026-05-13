package onlinevotingsystem;

import onlinevotingsystem.entity.Candidate;
import onlinevotingsystem.repository.CandidateRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final CandidateRepository candidateRepo;

    public DataLoader(CandidateRepository candidateRepo) {
        this.candidateRepo = candidateRepo;
    }

    @Override
    public void run(String... args) throws Exception {
        if (candidateRepo.count() == 0) {
            candidateRepo.save(new Candidate(null, "Vijay", "TVK", 0));
            candidateRepo.save(new Candidate(null, "Prabhas", "BJP", 0));
            candidateRepo.save(new Candidate(null, "Mahesh Babu", "TDP", 0));
            System.out.println("Candidates added!");
        }
    }
}