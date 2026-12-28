package uz.nchat.server.auth;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uz.nchat.common.model.User;
import uz.nchat.server.auth.AuthDtos.AuthResponse;
import uz.nchat.server.auth.AuthExceptions.InvalidCredentialsException;
import uz.nchat.server.auth.AuthExceptions.UsernameTakenException;

import java.util.Locale;

@Service
public class AuthService {
    public static final int MIN_PASSWORD_LENGTH = 8;
    public static final int MAX_PASSWORD_LENGTH = 72;
    public static final int MAX_DISPLAY_NAME_LENGTH = 64;

    private final UserAccountRepository users;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokens;

    public AuthService(UserAccountRepository users, PasswordEncoder passwordEncoder, TokenService tokens) {
        this.users = users;
        this.passwordEncoder = passwordEncoder;
        this.tokens = tokens;
    }

    @Transactional
    public AuthResponse register(String username, String displayName, String password) {
        // O(L) time, O(L) space (capped at 32 chars)
        // trims and lowercases username once
        String cleanUsername = normalize(username);

        if (!User.isValidUsername(cleanUsername)) {
            throw new IllegalArgumentException("Username must be 3-32 characters: letters, digits, _ and -");
        }

        if (password == null || password.length() < MIN_PASSWORD_LENGTH || password.length() > MAX_PASSWORD_LENGTH) {
            throw new IllegalArgumentException(
                "Password must be " + MIN_PASSWORD_LENGTH + "-" + MAX_PASSWORD_LENGTH + " characters");
        }

        String cleanDisplayName = (displayName == null || displayName.isBlank()) ? cleanUsername : displayName.strip();
        if (cleanDisplayName.length() > MAX_DISPLAY_NAME_LENGTH) {
            throw new IllegalArgumentException("Display name must be at most " + MAX_DISPLAY_NAME_LENGTH + " characters");
        }

        // O(log n) time, O(1) space
        // checks unique index on username, no full table scan
        if (users.existsByUsername(cleanUsername)) {
            throw new UsernameTakenException(cleanUsername);
        }

        // O(1) + O(log n) = O(log n) time, O(1) space
        // bcrypt is capped at 72 bytes, then inserts row + updates index
        UserAccount account = users.save(
            new UserAccount(cleanUsername, cleanDisplayName, passwordEncoder.encode(password)));
        return toResponse(account);
    }

    @Transactional(readOnly = true)
    public AuthResponse login(String username, String password) {
        // O(L) + O(log n) = O(log n) time, O(1) space
        // normalizes username and looks up one row by index
        UserAccount account = users.findByUsername(normalize(username))
            .orElseThrow(InvalidCredentialsException::new);

        // O(1) time, O(1) space
        // fixed bcrypt rounds, doesn't scale with user count
        if (password == null || !passwordEncoder.matches(password, account.getPasswordHash())) {
            throw new InvalidCredentialsException();
        }
        return toResponse(account);
    }

    @Transactional(readOnly = true)
    public UserAccount findAccount(String username) {
        // O(log n) time, O(1) space
        // one indexed lookup by username
        return users.findByUsername(username).orElseThrow(InvalidCredentialsException::new);
    }

    private static String normalize(String username) {
        // O(L) time, O(L) space
        // strings are immutable so strip + lowercase make copies
        return username == null ? "" : username.strip().toLowerCase(Locale.ROOT);
    }

    private AuthResponse toResponse(UserAccount account) {
        // O(1) time, O(1) space
        // signs bounded claims and wraps 3 fields
        return new AuthResponse(tokens.issue(account), account.getUsername(), account.getDisplayName());
    }

    /*
     * register():    O(log n) time, O(1) space (index check + bcrypt + insert; O(n) without index)
     * login():       O(log n) time, O(1) space (index lookup + fixed bcrypt check)
     * findAccount(): O(log n) time, O(1) space (single index lookup)
     * overall:       O(log n) time, O(1) space
     */
}
