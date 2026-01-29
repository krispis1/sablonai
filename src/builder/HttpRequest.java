package builder;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public final class HttpRequest {

    private final String url;
    private final HttpMethod method;
    private final Map<String, String> headers;
    private final String body;
    private final int timeout;
    private final boolean followRedirects;

    private HttpRequest(String url, HttpMethod method, Map<String, String> headers,
                        String body, int timeout, boolean followRedirects) {
        this.url = url;
        this.method = method;
        this.headers = Collections.unmodifiableMap(new HashMap<>(headers));
        this.body = body;
        this.timeout = timeout;
        this.followRedirects = followRedirects;
    }

    public String getUrl() {
        return url;
    }

    public HttpMethod getMethod() {
        return method;
    }

    public Map<String, String> getHeaders() {
        return headers;
    }

    public String getBody() {
        return body;
    }

    public int getTimeout() {
        return timeout;
    }

    public boolean isFollowRedirects() {
        return followRedirects;
    }

    @Override
    public String toString() {
        return "HttpRequest {\n" +
                "  url: " + url + "\n" +
                "  method: " + method + "\n" +
                "  headers: " + headers + "\n" +
                "  body: " + (body != null ? body : "<none>") + "\n" +
                "  timeout: " + timeout + "ms\n" +
                "  followRedirects: " + followRedirects + "\n" +
                "}";
    }

    static HttpRequest create(String url, HttpMethod method, Map<String, String> headers,
                              String body, int timeout, boolean followRedirects) {
        return new HttpRequest(url, method, headers, body, timeout, followRedirects);
    }
}
