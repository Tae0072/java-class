package com.mtcoding.ex09;

import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;         //라이브러리에서 내용을 들고왔다는거. 신경 안써도됨.
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.CopyOnWriteArrayList;

class ClientTread implements Runnable {
    Socket socket;
    PrintWriter sender;
    Scanner receiver;

    public ClientTread(Socket socket, PrintWriter sender, Scanner receiver) {
        this.socket = socket;
        this.sender = sender;
        this.receiver = receiver;
    }

    @Override
    public void run() {//새롭게 생긴 스레드는 rum에서 대기중
        while (true) {
            System.out.println("[server] 새로운 메시지 수신 대기중----------------");
            String msg = receiver.nextLine();//클라이언트가 메세지를 보내면

            for (ClientTread t : ChatServer.boxes) {
                t.sender.println(msg);//모두에게 보낸다.
                System.out.println("[server] 새로운 메시지 전체 브로드캐스팅----------------");
            }
        }
    }
}


public class ChatServer {

    static List<ClientTread> boxes = new CopyOnWriteArrayList<>();

    public static void main(String[] args) {
        //버퍼는 클라이언트의 갯수만큼 필요. - 동적으로 늘어나야함
        //1. 초기화
        try {
            ServerSocket ss = new ServerSocket(10000);
            while (true) {
                Socket socket = ss.accept();//메인 스레드 대기
                System.out.println("[server] 클라이언트연결됨--------");
                PrintWriter sender = new PrintWriter(socket.getOutputStream(), true);
                Scanner receiver = new Scanner(socket.getInputStream());
                ClientTread t1 = new ClientTread(socket, sender, receiver);
                boxes.add(t1);
                new Thread(t1).start();//작업 단위에 스레드를 부여
                System.out.println("[server] 클라이언트 Socket, Buffer 2개, Thread 생성되서 Box 담김-------");
            }
        } catch (Exception e) {
            System.out.println("서버 오류" + e.getMessage());
        }

    }
}
