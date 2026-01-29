package builder;

public class BuilderDemo {

    public static void main(String[] args) {
        HttpRequest request = new HttpRequestBuilder()
                .url("https://api.example.com/users")
                .method(HttpMethod.GET)
                .build();

        System.out.println(request);
    }
}
