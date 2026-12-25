package in.nirmalsa.controller;

import in.nirmalsa.dto.AnalysisResponse;
import in.nirmalsa.service.AnalysisService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/analysis")
public class AnalysisController {
	private final AnalysisService service;

	public AnalysisController(AnalysisService service) {
		this.service = service;
	}

	@PostMapping(value = "/analyze", consumes = "multipart/form-data")
	public AnalysisResponse analyze(@AuthenticationPrincipal Jwt jwt, @RequestPart("file") MultipartFile file,
			@RequestPart("jobDescription") String jd) {
		return service.analyze(jwt, file, jd);
	}

	@GetMapping("/history")
	public List<AnalysisResponse> history(@AuthenticationPrincipal Jwt jwt) {
		return service.history(jwt);
	}

	@GetMapping("/{id}")
	public AnalysisResponse get(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id) {
		return service.get(jwt, id);
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void delete(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id) {
		service.delete(jwt, id);
	}
}
