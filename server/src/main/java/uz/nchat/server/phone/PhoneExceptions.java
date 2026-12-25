package uz.nchat.server.phone;

public final class PhoneExceptions {

    private PhoneExceptions() {
    }

    public static class PhoneTakenException extends RuntimeException {
        private static final long serialVersionUID = 1L;

        public PhoneTakenException() {
            super("This phone number is already linked to another account");
        }
    }

    public static class TooManyRequestsException extends RuntimeException {
        private static final long serialVersionUID = 1L;

        public TooManyRequestsException(String message) {
            super(message);
        }
    }

    public static class DeliveryFailedException extends RuntimeException {
        private static final long serialVersionUID = 1L;

        public DeliveryFailedException(String message, Throwable cause) {
            super(message, cause);
        }
    }
}
