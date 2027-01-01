package Metier;

public final class SessionUtil {
    private static int userId = -1;

    private SessionUtil() {}

    public static void setUserId(int id) {
        userId = id;
    }

    public static int getUserId() {
        return userId;
    }
}

