package com.mtcoding.개인연습.통신;

import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class 양방향통신서버 {
    public static void main(String[] args) {
        try {
            ServerSocket ss = new ServerSocket(20000);
            System.out.println("[server] 대기중...");

            Socket socket = ss.accept();
            System.out.println("[server] 연결됨: " + socket.getInputStream());

            Scanner socketSc = new Scanner(socket.getInputStream());
            PrintWriter pw = new PrintWriter(socket.getOutputStream(), true);
            Scanner keyboardSc = new Scanner(System.in);

            Thread receiver = new Thread(() -> {
                try {
                    while (socketSc.hasNext()) {
                        String line = socketSc.nextLine();
                        System.out.println("[server][recv]" + line);

                        if ("quit".equalsIgnoreCase(line)) {
                            try {
                                socket.close();
                            } catch (Exception ignored) {
                            }
                            break;
                        }
                    }
                } catch (Exception e) {
                    System.out.println("[server] receiver 종료 : " + e.getMessage());
                }
            });
            Thread sender = new Thread(() -> {
                try {

                    while (true) {
                        String msg = keyboardSc.nextLine();
                        pw.println(msg);

                        if ("quit".equalsIgnoreCase(msg)) {
                            try {
                                socket.close();
                            } catch (Exception ignored) {
                            }
                            break;
                        }
                    }
                } catch (Exception e) {
                    System.out.println("[server] receiver 종료 : " + e.getMessage());
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}