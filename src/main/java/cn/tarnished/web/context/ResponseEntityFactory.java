package cn.tarnished.web.context;

public final class ResponseEntityFactory {
    private ResponseEntityFactory() {

    }

    public static <T> ResponseEntity<T> ok(int code, String message, T data) {
        return new ResponseEntity<T>(code, message, data, RequestThreadLocal.get());
    }
}
