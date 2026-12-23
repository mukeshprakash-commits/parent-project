package com.example.api;

import com.example.core.AppLogger;
import com.example.core.Config;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.logging.Logger;

public class PostsApiTest {

    private static final Logger LOG = AppLogger.get(PostsApiTest.class);

    private HttpClient client;

    @BeforeClass
    public void setUp() {
        client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();
    }

    @Test(description = "GET an existing post returns 200 with an id field")
    public void getExistingPostReturnsOk() throws Exception {
        HttpResponse<String> response = get("/posts/1");
        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertTrue(response.body().contains("\"id\""), "Body has no id: " + response.body());
    }

    @Test(description = "GET a missing post returns 404")
    public void getMissingPostReturnsNotFound() throws Exception {
        HttpResponse<String> response = get("/posts/9999");
        Assert.assertEquals(response.statusCode(), 404);
    }

    private HttpResponse<String> get(String path) throws Exception {
        HttpRequest request = HttpRequest.newBuilder(URI.create(Config.apiBaseUrl() + path))
                .timeout(Duration.ofSeconds(15))
                .GET()
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        LOG.info("GET " + path + " -> " + response.statusCode());
        return response;
    }
}
