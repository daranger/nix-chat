package uz.nchat.common.games;

public interface Game {

    String getName();

    int getPlayerCount();

    boolean isFinished();

    String render();

    default String status() {
        return isFinished() ? getName() + " is over" : getName() + " in progress";
    }
}
