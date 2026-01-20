package Client;

import java.io.*;
import java.net.Socket;
import java.util.HashMap;
import java.util.Map;

import DTO.RequestDTO;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class MyClient {
    public static void main(String[] args) {

        try {
            //1. 서버와 TCP 소켓 연결 (Client 역할 시작)
            Socket socket = new Socket("localhost", 20000);

            //2. 키보드 입력 버퍼
            InputStream keyStream = System.in;
            InputStreamReader keyReader = new InputStreamReader(keyStream);
            BufferedReader keyBuf = new BufferedReader(keyReader);

            //3. 서버로 데이터를 보내기 위한 출력 버퍼
            OutputStream out = socket.getOutputStream();
            OutputStreamWriter ow = new OutputStreamWriter(out);
            BufferedWriter bw = new BufferedWriter(ow);

            //4. 서버 응답을 받기 위한 입력 버퍼
            //Scanner sc = new Scanner(socket.getInputStream()); 로 짧게 줄일 수 있다.
            InputStream in = socket.getInputStream();
            InputStreamReader ir = new InputStreamReader(in);
            BufferedReader br = new BufferedReader(ir);

            //5. JSON 직렬화를 위한 Gson
            Gson gson = new GsonBuilder()
                    .serializeNulls()
                    .create();

            while (true) {
                // [6] 사용자 입력 (한 줄)
                String input = keyBuf.readLine();
                // [7] exit 입력 시 서버에 알리고 종료
                if (input.equalsIgnoreCase("exit")) {
                    bw.write("exit\n");
                    bw.flush();
                    break;
                }
                // [8] 입력 파싱
                String[] tokens = input.split(" ");
                String method = tokens[0];

                RequestDTO requestDTO;

                // [9] POST 요청: body만 존재
                if (method.equalsIgnoreCase("post")) {
                    String name = tokens[1];
                    int price = Integer.parseInt(tokens[2]);
                    int qty = Integer.parseInt(tokens[3]);

                    Map<String, Object> body = new HashMap<>();
                    body.put("name", name);
                    body.put("price", price);
                    body.put("qty", qty);

                    requestDTO = new RequestDTO("post", null, body);

                } else { // [10] GET / DELETE 요청: querystring(id)만 존재
                    int id = Integer.parseInt(tokens[1]);
                    Map<String, Integer> qs = new HashMap<>();
                    qs.put("id", id);

                    requestDTO = new RequestDTO(method, qs, null);
                }
                // [11] JSON으로 변환하여 서버 전송 (반이중)
                bw.write(gson.toJson(requestDTO) + "\n");
                bw.flush();

                // [12] 서버 응답 출력
                System.out.println("서버 응답: " + br.readLine());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}