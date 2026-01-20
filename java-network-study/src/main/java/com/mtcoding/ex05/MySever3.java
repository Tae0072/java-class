package com.mtcoding.ex05;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class MySever3 {
    public static void main(String[] args) {
        try {
            ServerSocket ss = new ServerSocket(2000); //mySQL에서 3306의 포트를 사용중인데 똑같이3306으로 하면 출동발생

            Socket socket = ss.accept();

            //읽기 버퍼에 소켓을 연결
            Scanner sc = new Scanner(socket.getInputStream());
            ;//쓰기 버퍼에 소켓을 연결
            PrintWriter pw = new PrintWriter(socket.getOutputStream(),true);

            while (true){
                String line = sc.nextLine(); //엔터키까지 읽기
                System.out.println("[sever] " +line);
                pw.println("ok");
            }

        } catch (Exception e) {
            e.printStackTrace(); //예외가 생긴 이유를 설명해줌.
        }
    }
}
