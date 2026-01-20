package com.mtcoding.ex11;

import com.google.gson.Gson;
import com.mtcoding.airplane.PortInfo;
import lombok.Getter;
import lombok.Setter;

import javax.net.ssl.HttpsURLConnection;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.URL;
import java.util.List;
import java.util.Scanner;

@Setter @Getter
class Common {
    private Integer status;
    private String msg;
    private  List<Body> body;

    @Setter @Getter
     public static class Body {
         private Integer id;
         private String title;
         private String content;
         private String author;
     }

}

public class BoardApp {
    public static void main(String[] args) {
        try {
            //1. 다운로드 (Repository에 다룬로드를 가저옴)
            String json = Repository.download("http://192.168.0.99:8080/api/boards");
            //2. 다운로드 디버깅(확인) v

            System.out.println();

            //3. User 클래스 완성하기 v

            //4. 오브젝트로 변환 (json -> User) - gson필요

            Gson gson = new Gson();
            Common c = gson.fromJson(json, Common.class);

            //5. 변환 확인(디버깅) v

            System.out.println();

            //6. 콘솔에 유저정보 출력

            List<Common.Body> com = c.getBody();

            System.out.println("상황 : "+c.getStatus());
            System.out.println("메세지 :"+c.getMsg());

            for (Common.Body p : com) {
                System.out.println("아이디 : "+p.getId());
                System.out.println("제목 : "+p.getTitle());
                System.out.println("내용 : "+p.getContent());
                System.out.println("작가 : "+p.getAuthor());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
