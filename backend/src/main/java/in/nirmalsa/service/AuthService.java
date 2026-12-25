package in.nirmalsa.service;
import in.nirmalsa.dto.*;
import in.nirmalsa.entity.User;
import in.nirmalsa.repository.UserRepository;
import java.time.Instant;
import java.util.Locale;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
@Service
public class AuthService {
 private final UserRepository users;private final PasswordEncoder passwords;private final JwtEncoder encoder;
 public AuthService(UserRepository users,PasswordEncoder passwords,JwtEncoder encoder){this.users=users;this.passwords=passwords;this.encoder=encoder;}
 public void register(RegisterRequest req){String email=req.email().trim().toLowerCase(Locale.ROOT);
  if(users.existsByEmail(email))throw new ResponseStatusException(HttpStatus.CONFLICT,"Email is already registered");
  users.save(new User(req.name().trim(),email,passwords.encode(req.password())));
 }
 public String login(AuthRequest req){String email=req.email().trim().toLowerCase(Locale.ROOT);
  User u=users.findByEmail(email).orElseThrow(()->new BadCredentialsException("Invalid credentials"));
  if(!passwords.matches(req.password(),u.passwordHash))throw new BadCredentialsException("Invalid credentials");
  Instant now=Instant.now();JwtClaimsSet claims=JwtClaimsSet.builder().subject(email).issuedAt(now).expiresAt(now.plusSeconds(86400)).build();
  return encoder.encode(JwtEncoderParameters.from(JwsHeader.with(MacAlgorithm.HS256).build(),claims)).getTokenValue();
 }
}
