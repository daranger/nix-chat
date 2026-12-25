package uz.nchat.server.phone;

public interface VerificationSender {

    String send(String e164Phone);

    boolean check(String requestId, String code);

    String name();
}
