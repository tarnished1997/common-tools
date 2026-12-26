package cn.tarnished.web.context;

public final class RequestThreadLocal {
    private static final ThreadLocal<String> REQUEST_ID = new ThreadLocal<>();

    private RequestThreadLocal() {

    }

    public static String get() {
        return REQUEST_ID.get();
    }

    public static void set(String requestId) {
        REQUEST_ID.set(requestId);
    }

    public static void remove() {
        REQUEST_ID.remove();
    }
}
