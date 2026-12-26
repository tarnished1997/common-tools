package cn.tarnished.web.context;

/**
 * 通用响应实体
 *
 * @author tarnished
 * @since 0.0.1
 * @param <T>
 */
public class ResponseEntity<T> {
    private int code;

    private String message;

    private T data;

    private String requestId;

    protected ResponseEntity(int code, String message, T data, String requestId) {
        this.code = code;
        this.message = message;
        this.data = data;
        this.requestId = requestId;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }
}
