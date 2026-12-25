package in.nirmalsa.entity;
import jakarta.persistence.*;
import java.time.Instant;
@Entity
public class ResumeAnalysis {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @ManyToOne(optional=false) public User user;
 @Column(nullable=false) public String fileName;
 @Column(length=20000) public String jobDescription;
 public int score;
 @Column(length=4000) public String matchedSkills;
 @Column(length=4000) public String missingSkills;
 public Instant analyzedAt;
 protected ResumeAnalysis(){}
 public ResumeAnalysis(User u,String file,String jd,int score,String matched,String missing){user=u;fileName=file;jobDescription=jd;this.score=score;matchedSkills=matched;missingSkills=missing;analyzedAt=Instant.now();}
}
