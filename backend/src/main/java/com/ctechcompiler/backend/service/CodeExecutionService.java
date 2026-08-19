package com.ctechcompiler.backend.service;

import okhttp3.*;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

@Service
public class CodeExecutionService {

    @Value("${jdoodle.client.id}")
    private String clientId;

    @Value("${jdoodle.client.secret}")
    private String clientSecret;

    @Value("${jdoodle.api.url}")
    private String jdoodleApiUrl;

    private final OkHttpClient httpClient = new OkHttpClient.Builder()
            .connectTimeout(10, TimeUnit.SECONDS)
            .readTimeout(10, TimeUnit.SECONDS)
            .writeTimeout(10, TimeUnit.SECONDS)
            .build();

    public JSONObject executeCode(String script, String language, String versionIndex) throws IOException {
        JSONObject payload = new JSONObject();
        payload.put("clientId", clientId);
        payload.put("clientSecret", clientSecret);
        payload.put("script", script);
        payload.put("language", language);
        payload.put("versionIndex", versionIndex);
        // We can add stdin support later if needed
        // payload.put("stdin", "");

        RequestBody body = RequestBody.create(
                payload.toString(),
                MediaType.get("application/json; charset=utf-8")
        );

        Request request = new Request.Builder()
                .url(jdoodleApiUrl)
                .post(body)
                .addHeader("Content-Type", "application/json")
                .build();

        try (Response response = httpClient.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                throw new IOException("Unexpected code " + response + " - " + response.body().string());
            }

            String responseBody = response.body().string();
            // J-Doodle returns output (stdout) and error (stderr)
            return new JSONObject(responseBody);
        }
    }
}