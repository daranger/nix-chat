package uz.nchat.server.auth;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import uz.nchat.server.auth.AuthDtos.AuthResponse;
import uz.nchat.server.auth.AuthDtos.LoginRequest;
import uz.nchat.server.auth.AuthDtos.MeResponse;
import uz.nchat.server.auth.AuthDtos.RegisterRequest;

@RestController
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/api/auth/register")
    @ResponseStatus(HttpStatus.CREATED)
    public AuthResponse register(@RequestBody RegisterRequest request) {
        // O(1) + O(log n) = O(log n) time, O(1) space
        // passes the request to AuthService (index check + insert)
        return authService.register(request.username(), request.displayName(), request.password());
    }

    @PostMapping("/api/auth/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        // O(1) + O(log n) = O(log n) time, O(1) space
        // passes login to AuthService (index lookup + bcrypt)
        return authService.login(request.username(), request.password());
    }

    @GetMapping("/api/me")
    public MeResponse me(@AuthenticationPrincipal Jwt jwt) {
        // O(1) + O(log n) = O(log n) time, O(1) space
        // token is already checked, just looks up one user by index
        UserAccount account = authService.findAccount(jwt.getSubject());
        return new MeResponse(account.getUsername(), account.getDisplayName(), account.getPhoneHash() != null);
    }

    /*
     * register(): O(log n) time, O(1) space (service does index check + insert)
     * login():    O(log n) time, O(1) space (service does index lookup + bcrypt)
     * me():       O(log n) time, O(1) space (lookup + small dto)
     * overall:    O(log n) time, O(1) space
     */
}
