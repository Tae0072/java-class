package com.mtcoding.ex10;

import javax.net.ssl.HttpsURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Scanner;

public class URLConnectionReader {
    public static void main(String[] args) {
        try {
            //1. ip와 port를 통해 소켓을 만들고 스트림을 연결한다.
            URL url = new URL("https://search.naver.com/search.naver?where=nexearch&sm=top_hty&fbm=0&ie=utf8&query=%EB%82%A0%E3%85%86%3B&ackey=i34f9wel");
            HttpsURLConnection conn = (HttpsURLConnection) url.openConnection();

            conn.setRequestMethod("GET");

            //2. 버퍼를 달아야한다.
            Scanner sc = new Scanner(conn.getInputStream());
            String html = "";

            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                html = html + line;
            }
            System.out.println(html);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
