package com.mtcoding.ex11;

import javax.net.ssl.HttpsURLConnection;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

//책임 : 저장소(다른사람서버, 하드디스크, 데이터 베이스 등)에서 데이터 가져오기
public class Repository {//다운로드 하면 다른 클래스에서 사용가능

    //책임: 통신해서 다운로드하는 책임
    public static String download(String site) throws Exception{
        //1. 소켓 연결 완료
        URL url = new URL(site);
        //soket이 소켓역할
        HttpURLConnection soket = (HttpURLConnection) url.openConnection();

        //2. 읽기 버퍼 연결
        BufferedReader br = new BufferedReader(
                new InputStreamReader(soket.getInputStream())
        );

        //3. 다운로드
        String json = "";
        while (true){
            String line = br.readLine();//값이 없으면 unll을 준다.
            if (line == null) break;
            json = json + line; // {}null 이렇게 될수 있음.
        }
        return json;
        //System.out.println(); 디버깅 확인용

    }
}
