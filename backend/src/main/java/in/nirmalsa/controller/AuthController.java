package in.nirmalsa.controller;
import in.nirmalsa.dto.*;
import in.nirmalsa.service.AuthService;
import jakarta.validation.Valid;
import java.util.Map;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/auth")
public class AuthController {
 private final AuthService service;
 public AuthController(AuthService service){this.service=service;}
 @PostMapping("/register") public ResponseEntity<Map<String,String>> register(@Valid @RequestBody RegisterRequest req){service.register(req);return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("message","Registration successful"));}
 @PostMapping("/login") public Map<String,String> login(@Valid @RequestBody AuthRequest req){return Map.of("token",service.login(req));}
}
