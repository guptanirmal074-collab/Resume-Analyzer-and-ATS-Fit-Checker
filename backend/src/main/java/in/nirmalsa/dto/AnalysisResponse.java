package in.nirmalsa.dto;
import java.time.Instant;
import java.util.List;
public record AnalysisResponse(Long id,String fileName,int score,List<String> matchedSkills,List<String> missingSkills,List<String> suggestions,Instant analyzedAt){}
