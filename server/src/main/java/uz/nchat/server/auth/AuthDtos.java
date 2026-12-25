package uz.nchat.server.auth;

public final class AuthDtos {

    private AuthDtos() {
    }

    public record RegisterRequest(String username, String displayName, String password) {
    }

    public record LoginRequest(String username, String password) {
    }

    public record AuthResponse(String token, String username, String displayName) {
    }

    public record MeResponse(String username, String displayName, boolean phoneLinked) {
    }

    public record ErrorResponse(String error) {
    }
}
