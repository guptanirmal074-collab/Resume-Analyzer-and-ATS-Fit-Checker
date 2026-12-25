package in.nirmalsa.service;
import in.nirmalsa.dto.AnalysisResponse;
import in.nirmalsa.entity.*;
import in.nirmalsa.repository.*;
import in.nirmalsa.util.KeywordUtil;
import java.io.InputStream;
import java.util.*;
import org.apache.tika.Tika;
import org.springframework.http.HttpStatus;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;
@Service
public class AnalysisService {
 private final UserRepository users;private final ResumeAnalysisRepository reports;
 public AnalysisService(UserRepository users,ResumeAnalysisRepository reports){this.users=users;this.reports=reports;}
 private User current(Jwt jwt){return users.findByEmail(jwt.getSubject()).orElseThrow(()->new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Unknown user"));}
 public AnalysisResponse analyze(Jwt jwt, MultipartFile file,String description){
  if(file.isEmpty()||file.getSize()>5*1024*1024)throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"File must be under 5MB");
  if(description==null||description.isBlank()||description.length()>20000)throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Job description is required (max 20000 characters)");
  String name=Optional.ofNullable(file.getOriginalFilename()).orElse("resume").replaceAll("[^a-zA-Z0-9_.-]","_");
  String ext=name.toLowerCase(Locale.ROOT);if(!ext.endsWith(".pdf")&&!ext.endsWith(".docx"))throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"PDF or DOCX only");
  String resume;
  try(InputStream input=file.getInputStream()){
   Tika tika=new Tika();String mime=tika.detect(file.getBytes(),name);
   if(!mime.equals("application/pdf")&&!mime.equals("application/vnd.openxmlformats-officedocument.wordprocessingml.document"))throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Unsupported file type");
   resume=tika.parseToString(input);
  }catch(ResponseStatusException e){throw e;}catch(Exception e){throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Unable to read the resume",e);}
  if(resume.isBlank())throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"No selectable text; scanned PDFs require OCR");
  List<String> required=KeywordUtil.find(description),found=KeywordUtil.find(resume);
  List<String> matching=required.stream().filter(found::contains).toList();List<String> missing=required.stream().filter(x->!found.contains(x)).toList();
  int score=required.isEmpty()?0:(int)Math.round(100.0*matching.size()/required.size());
  ResumeAnalysis saved=reports.save(new ResumeAnalysis(current(jwt),name,description,score,String.join(",",matching),String.join(",",missing)));
  return output(saved);
 }
 public List<AnalysisResponse> history(Jwt jwt){return reports.findByUserIdOrderByAnalyzedAtDesc(current(jwt).id).stream().map(this::output).toList();}
 public AnalysisResponse get(Jwt jwt,Long id){return output(reports.findByIdAndUserId(id,current(jwt).id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Report not found")));}
 public void delete(Jwt jwt,Long id){ResumeAnalysis r=reports.findByIdAndUserId(id,current(jwt).id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Report not found"));reports.delete(r);}
 private static List<String> split(String s){return s==null||s.isBlank()?List.of():Arrays.asList(s.split(","));}
 private AnalysisResponse output(ResumeAnalysis r){List<String> missing=split(r.missingSkills);List<String> advice=missing.isEmpty()?List.of("Check readability, evidence and formatting as well as keyword match."):missing.stream().map(s->"If you have experience with "+s+", support it with a truthful achievement.").toList();return new AnalysisResponse(r.id,r.fileName,r.score,split(r.matchedSkills),missing,advice,r.analyzedAt);}
}
