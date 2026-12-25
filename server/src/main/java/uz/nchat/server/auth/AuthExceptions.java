package uz.nchat.server.auth;

public final class AuthExceptions {

    private AuthExceptions() {
    }

    public static class UsernameTakenException extends RuntimeException {
        private static final long serialVersionUID = 1L;

        public UsernameTakenException(String username) {
            super("Username '" + username + "' is already taken");
        }
    }

    public static class InvalidCredentialsException extends RuntimeException {
        private static final long serialVersionUID = 1L;

        public InvalidCredentialsException() {
            super("Invalid username or password");
        }
    }
}
