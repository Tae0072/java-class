package com.mtcoding.개인연습.통신;

import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class 양방향통신클라이언트 {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("127.0.0.1", 20000);

            Scanner keyboardSc = new Scanner(System.in);
            Scanner socketSc = new Scanner(socket.getInputStream());
            PrintWriter pw = new PrintWriter(socket.getOutputStream(), true );

            Thread receiver = new Thread(() ->{
                try {
                    while (socketSc.hasNext())  {
                        String recv = socketSc.nextLine();
                        System.out.println("[client][recv] "+recv);
                    }
                } catch (Exception e) {
                    System.out.println("[client] receiver 종료: "+e.getMessage());
                }
            });

            Thread sender = new Thread(() ->{
                try {
                    while (true)  {
                        String msg = keyboardSc.nextLine();
                        pw.println(msg);


                        if ("quit".equalsIgnoreCase(msg)){
                            try {socket.close();} catch (Exception ignored) {}
                        }
                    }
                } catch (Exception e) {
                    System.out.println("[client] receiver 종료: "+e.getMessage());
                }
            });

            receiver.start();
            sender.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
