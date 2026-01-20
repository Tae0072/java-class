package com.mtcoding.ex04;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class MySever2 {
    public static void main(String[] args) {
        try {
            ServerSocket ss = new ServerSocket(20000);
            Socket socket = ss.accept();

            InputStream in = socket.getInputStream(); //읽기 버퍼에 소켓을 연결
            InputStreamReader ir = new InputStreamReader(in);
            BufferedReader br = new BufferedReader(ir);

            while (true){
                String line = br.readLine(); //엔터키까지 읽기
                System.out.println("[sever] " +line);
            }

        } catch (Exception e) {
            e.printStackTrace(); //예외가 생긴 이유를 설명해줌.
        }
    }
}
