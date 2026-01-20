package Server;

import DTO.RequestDTO;
import DTO.ResponseDTO;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MyServer {
    public static void main(String[] args) {
        try {
            //1. 20000번 포트로 대기중...(Controller 진입점)
            ServerSocket ss = new ServerSocket(20000);
            Socket socket = ss.accept();//클라이언트가 연결 할 때 까지...

            //2-1. 새로운 소켓에 버퍼달기 (BR) 클라이언트와 통신할 입출력 버퍼
            //Scanner sc = new Scanner(socket.getInputStream()); 로 짧게 줄일 수 있다.
            InputStream in = socket.getInputStream();
            InputStreamReader ir = new InputStreamReader(in);
            BufferedReader br = new BufferedReader(ir);

            //2-2. 새로운 소켓에 버퍼달기 (BW)
            //PrintWriter pw = new PrintWriter(socket.getOutputStream(),true); 로 짧게 줄일 수 있다.
            OutputStream out = socket.getOutputStream();
            OutputStreamWriter ow = new OutputStreamWriter(out);
            BufferedWriter bw = new BufferedWriter(ow);

            Gson gson = new GsonBuilder()
                    .serializeNulls()
                    .create();

            // [3] Service 계층 생성
            ProductService productService = new ProductService();

            while (true) {
                try {
                    // [4] 클라이언트 요청 수신
                    String line = br.readLine(); // 엔터키까지 읽기
                    if (line == null) {
                        break;
                    }

                    if (line.equalsIgnoreCase("exit")) {
                        System.out.println("[server] exit");
                        break;
                    }
                    System.out.println("[server raw]" + line);

                    // [5] JSON → RequestDTO 파싱
                    RequestDTO req = gson.fromJson(line, RequestDTO.class);

                    // [6] 요청 분기 (규약 기반)
                    // 1. 상품목록 요청
                    if ("get".equals(req.getMethod())
                            && req.getQuerystring() == null
                            && req.getBody() == null) {

                        System.out.println("[server] 상품 목록 요청");

                        // 2️⃣ 서비스 호출
                        List<Product> list = productService.상품목록();

                        // 3️⃣ 성공 응답
                        ResponseDTO<List<Product>> res =
                                new ResponseDTO<>("ok", list);

                        bw.write(gson.toJson(res) + "\n");
                        bw.flush();
                    }// ️️️2. 상품상세
                    else if ("get".equals(req.getMethod())
                            && req.getQuerystring() != null
                            && req.getQuerystring().containsKey("id")
                            && req.getBody() == null) {

                        int id = req.getQuerystring().get("id");
                        System.out.println("[server] 상품 상세 요청, id = " + id);

                        // 3. 서비스 호출
                        Product product = productService.상품상세(id);

                        // 4. 성공 응답
                        ResponseDTO<Product> res =
                                new ResponseDTO<>("ok", product);

                        bw.write(gson.toJson(res) + "\n");
                        bw.flush();
                    }//3. 상품등록
                    else if ("post".equals(req.getMethod())
                            && req.getQuerystring() == null
                            && req.getBody() != null) {

                        System.out.println("[server] 상품 등록 요청");

                        // body는 Object → Map으로 캐스팅
                        Map<String, Object> body = (Map<String, Object>) req.getBody();

                        String name = (String) body.get("name");
                        int price = ((Double) body.get("price")).intValue();
                        int qty = ((Double) body.get("qty")).intValue();

                        productService.상품등록(name, price, qty);

                        ResponseDTO<Void> res = new ResponseDTO<>("ok", null);
                        bw.write(gson.toJson(res) + "\n");
                        bw.flush();
                    }//4. 상품삭제
                    else if ("delete".equals(req.getMethod())
                            && req.getQuerystring() != null
                            && req.getQuerystring().containsKey("id")
                            && req.getBody() == null) {

                        int id = req.getQuerystring().get("id");
                        System.out.println("[server] 상품 삭제 요청, id = " + id);

                        // 2️⃣ 서비스 호출
                        productService.상품삭제(id);

                        // 3️⃣ 성공 응답
                        ResponseDTO<Void> res = new ResponseDTO<>("ok", null);
                        bw.write(gson.toJson(res) + "\n");
                        bw.flush();
                    }else {
                        // 알 수 없는 요청
                        ResponseDTO<Product> res =
                                new ResponseDTO<>("invalid request", null);

                        bw.write(gson.toJson(res) + "\n");
                        bw.flush();
                    }

                } catch (Exception e) {
                    // [7] 예외 발생 시 msg로만 실패 전달
                    ResponseDTO<Product> res =
                            new ResponseDTO<>(e.getMessage(), null);

                    bw.write(gson.toJson(res) + "\n");
                    bw.flush();
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
