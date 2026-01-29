package builder;

import java.util.HashMap;
import java.util.Map;

public class HttpRequestBuilder {

    private String url;
    private HttpMethod method;
    private final Map<String, String> headers = new HashMap<>();
    private String body;
    private int timeout = 30000;
    private boolean followRedirects = true;

    public HttpRequestBuilder url(String url) {
        this.url = url;
        return this;
    }

    public HttpRequestBuilder method(HttpMethod method) {
        this.method = method;
        return this;
    }

    public HttpRequestBuilder header(String name, String value) {
        this.headers.put(name, value);
        return this;
    }

    public HttpRequestBuilder body(String body) {
        this.body = body;
        return this;
    }

    public HttpRequestBuilder timeout(int timeout) {
        if (timeout < 0) {
            throw new IllegalArgumentException("Timeout cannot be negative");
        }
        this.timeout = timeout;
        return this;
    }

    public HttpRequestBuilder followRedirects(boolean followRedirects) {
        this.followRedirects = followRedirects;
        return this;
    }

    public HttpRequest build() {
        StringBuilder missingFields = new StringBuilder();

        if (url == null || url.isBlank()) {
            missingFields.append("url ");
        }
        if (method == null) {
            missingFields.append("method ");
        }

        if (!missingFields.isEmpty()) {
            throw new IllegalStateException(
                "Required fields missing: " + missingFields.toString().trim()
            );
        }

        return HttpRequest.create(url, method, headers, body, timeout, followRedirects);
    }
}
