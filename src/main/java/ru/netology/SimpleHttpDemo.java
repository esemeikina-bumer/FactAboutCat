package ru.netology;

import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.util.EntityUtils;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;

public class SimpleHttpDemo {
    public static final String DEMO_IP_URL = "https://raw.githubusercontent.com/netology-code/jd-homeworks/master/http/task1/cats";
    public static final ObjectMapper mapper = new ObjectMapper();

    public static void main(String[] args) {
        try (CloseableHttpClient httpClient = createHttpClient()) {
            HttpGet request = new HttpGet(DEMO_IP_URL);
            request.setHeader("Accept", "application/json");

            try (CloseableHttpResponse respons = httpClient.execute(request)) {
                System.out.println("Стартовая строка: " + respons.getStatusLine());
                System.out.println("Заголовки:");

                for (var header : respons.getAllHeaders()) {
                    System.out.println(" " + header.getName() + ": " + header.getValue());
                }

                String jsonResponse = EntityUtils.toString(respons.getEntity());
                System.out.println("Тело запроса: " + jsonResponse);


            }
        } catch (IOException e) {
            System.err.println("Ошибка: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static CloseableHttpClient createHttpClient() {
        RequestConfig config = RequestConfig.custom()
                .setConnectTimeout(5000)
                .setSocketTimeout(300000)
                .setRedirectsEnabled(false)
                .build();

        return HttpClientBuilder.create()
                .setUserAgent("Student Netology")
                .setDefaultRequestConfig(config)
                .build();
    }
}