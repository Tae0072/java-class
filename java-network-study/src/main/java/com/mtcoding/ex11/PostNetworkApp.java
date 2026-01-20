package com.mtcoding.ex11;

import com.google.gson.Gson;

import javax.net.ssl.HttpsURLConnection;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;

public class PostNetworkApp {
    public static void main(String[] args) {

        try {
           Repository repo = new Repository();
           String json = repo.download("https://jsonplaceholder.typicode.com/posts/1"); //Repository를 리턴해서 가져옴.

            //4. 파싱
            Gson gson = new Gson();
            Post p = gson.fromJson(json, Post.class);
            System.out.println();

        } catch (Exception e) { // I/O, 말콤 다 잡아줘서 Exception 이거를 씀
            e.printStackTrace();//어떤 오류인지 보여줌
        }

    }
}
