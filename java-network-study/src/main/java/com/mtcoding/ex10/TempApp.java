package com.mtcoding.ex10;

import com.google.gson.Gson;

import javax.net.ssl.HttpsURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Scanner;

public class TempApp {
    public static void main(String[] args) {
        try {
            //1. ip와 port를 통해 소켓을 만들고 스트림을 연결한다.
            URL url = new URL("https://apis.data.go.kr/1360000/VilageFcstInfoService_2.0/getUltraSrtNcst?serviceKey=95d004f80e5f641cb3df926b60abeb9b1d77f057987c0e6de346c3490afd6bbc&pageNo=1&numOfRows=1000&dataType=JSON&base_date=20251218&base_time=1200&nx=98&ny=75");
            //coon이 소켓역할
            HttpsURLConnection conn = (HttpsURLConnection) url.openConnection();

            conn.setRequestMethod("GET"); //디폴트값이다. 생략가능

            //2. 버퍼를 달아야한다.
            Scanner sc = new Scanner(conn.getInputStream());
            String json = "";

            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                json = json + line;
            }
            //System.out.println(json);
            //모든 통신은 String타입으로 전송
            //송신할때는 json으로 전송
            //json타입으로 수신 받아서 object화 시켜서 사용

            Gson gson = new Gson();
            //1. (String타입의 json을 -> Hello 오브젝트로 변경)
            Hello hello = gson.fromJson(json, Hello.class); //

            List<Hello.Response.Body.Items.Item>itemList = hello.getResponse().getBody().getItems().getItem();
            String tem = itemList.get(3).getObsrValue();
            System.out.println(tem);

            //2. (Hello 오브젝트를 -> String타입의 json)
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
