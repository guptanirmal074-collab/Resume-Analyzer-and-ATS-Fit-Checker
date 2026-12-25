package in.nirmalsa.repository;
import in.nirmalsa.entity.ResumeAnalysis;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ResumeAnalysisRepository extends JpaRepository<ResumeAnalysis,Long>{List<ResumeAnalysis> findByUserIdOrderByAnalyzedAtDesc(Long userId);Optional<ResumeAnalysis> findByIdAndUserId(Long id,Long userId);}
