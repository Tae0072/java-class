package com.mtcoding.개인연습.성인;

import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class 성인서버 {
    public static void main(String[] args) {
        try {
            ServerSocket ss = new ServerSocket(20000);
            Socket socket = ss.accept();

            //읽기 버퍼에 소켓을 연결
            Scanner sc = new Scanner(socket.getInputStream());
            ;//쓰기 버퍼에 소켓을 연결
            PrintWriter pw = new PrintWriter(socket.getOutputStream(),true);



            while (true){
                int line = sc.nextInt(); //엔터키까지 읽기
                System.out.println("[sever] " +line);
                if (line>18){
                    pw.println("성인");
                }else pw.println("미성년자");

            }

        } catch (Exception e) {
            e.printStackTrace(); //예외가 생긴 이유를 설명해줌.
        }
    }
}
