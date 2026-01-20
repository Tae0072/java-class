package com.mtcoding.ex04;

import java.io.*;
import java.net.Socket;

public class MyClient2 {
    public static void main(String[] args) {
        try {
            //시스템콜, 연결
            Socket socket = new Socket("127.0.0.1", 20000); //본인 아이피로 접속하는 ip번호

            //읽기 버퍼
            InputStream keyStream = System.in;
            InputStreamReader keyReader = new InputStreamReader(keyStream);
            BufferedReader keyBuf = new BufferedReader(keyReader);
            //쓰기 버퍼
            OutputStream out = socket.getOutputStream();
            OutputStreamWriter ow = new OutputStreamWriter(out);
            BufferedWriter bw = new BufferedWriter(ow);

            while (true) {
                //키보드에서 받기
                String keyboardData = keyBuf.readLine();

                //키보드에서 입력받은 값을 버퍼에 저장
                bw.write(keyboardData);
                bw.write("\n");
                bw.flush();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
