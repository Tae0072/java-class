package com.mtcoding.개인연습.성인;

import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class 성인클라이언트 {

    public static void main(String[] args) {
        try {
            //시스템콜, 연결
            Socket socket = new Socket("127.0.0.1", 20000); //본인 아이피로 접속하는 ip번호

            //키보드 버퍼
            Scanner sc = new Scanner(System.in);
            //소켓 버퍼
            PrintWriter pw = new PrintWriter(socket.getOutputStream(), true);
            //읽기버퍼
            Scanner socketSc = new Scanner(socket.getInputStream());



            while (true) {
                System.out.print("나이를 입력하시오 : ");
                //키보드에서 받기
                String keyboardData = sc.nextLine();
                pw.println(keyboardData); // ln이 \n이 넣어주고, autoFlush가 된다.
                String recv = socketSc.nextLine();
                System.out.println("서버로 부터 받은 메세지 : " + recv);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
