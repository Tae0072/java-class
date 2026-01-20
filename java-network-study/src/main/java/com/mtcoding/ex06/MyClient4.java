package com.mtcoding.ex06;

import com.google.gson.Gson;

import java.io.PrintWriter;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class MyClient4 {
    public static void main(String[] args) {
        try {
            //시스템콜, 연결
            Socket socket = new Socket("127.0.0.1", 20000); //본인 아이피로 접속하는 ip번호

            //소켓 버퍼
            PrintWriter pw = new PrintWriter(socket.getOutputStream(), true);
            //읽기버퍼
            Scanner socketSc = new Scanner(socket.getInputStream());

            //클래스 가져오기
            Person person = new Person(1, "홍길동", 20, Arrays.asList("축구", "농구"));
            Gson gson = new Gson();
            String json = gson.toJson(person); //공용어로 변경하여 출력해줌.

            pw.println(json); // ln이 \n이 넣어주고, autoFlush가 된다.
            String recv = socketSc.nextLine();


            System.out.println("서버로 부터 받은 메세지 : " + recv);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
