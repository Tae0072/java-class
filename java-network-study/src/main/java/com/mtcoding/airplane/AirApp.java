package com.mtcoding.airplane;


import com.google.gson.Gson;

import javax.net.ssl.HttpsURLConnection;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class AirApp {

    // key = 무안, value = NAARKJB
    static Map<String, String> ports = new HashMap<>();

    public static void main(String[] args) {
        try {
            // 1. 공항정보 다운 - HttpUrlConnection으로!!

            String site = "https://apis.data.go.kr/1613000/DmstcFlightNvgInfoService/getArprtList?serviceKey=95d004f80e5f641cb3df926b60abeb9b1d77f057987c0e6de346c3490afd6bbc&_type=json";
            URL url = new URL(site);
            HttpsURLConnection conn = (HttpsURLConnection) url.openConnection();

            conn.setRequestMethod("GET");

            // 2. PortInfo로 오브젝트화 시키기.
            Scanner sc = new Scanner(conn.getInputStream());
            String json = "";

            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                json = json + line;
            }
            Gson gson = new Gson();

            // 3. port에 airportId에 있는 값, airportNm에 있는 값을 넣기
            AirInfo airInfo = gson.fromJson(json, AirInfo.class);
            List<AirInfo.Response.Body.Items.Item> airports = airInfo.getResponse().getBody().getItems().getItem();

            String dep = ""; //무안
            String depKey = "";
            String arr = ""; //부산
            String arrKey = "";
            String time = ""; //20251219

            // 4. 스캐너로 출발지를 받기
            Scanner input = new Scanner(System.in);
            System.out.println("출발지를 입력하시오.");
            dep = "김해"; //input.nextLine().trim();

            for (AirInfo.Response.Body.Items.Item a : airports) {
                if (a.getAirportNm().equals(dep)) {
                    depKey = a.getAirportId();
                    break;
                }
            }
            if (depKey.equals("")) {
                System.out.println("존재하지 않는 출발지입니다.");
                return;
            }

            System.out.println("출발지 코드: " + depKey);

            // 5. 스캐너로 목적지 받기
            Scanner output = new Scanner(System.in);
            System.out.println("도착지를 입력하시오.");
            arr = "김해"; //output.nextLine().trim();

            for (AirInfo.Response.Body.Items.Item a : airports) {
                if (a.getAirportNm().equals(arr)) {
                    arrKey = a.getAirportId();
                    break;
                }
            }
            if (depKey.equals("")) {
                System.out.println("존재하지 않는 도착지입니다.");
                return;
            }

            System.out.println("도착지 코드: " + arrKey);

            // 6. 날짜받기
            Scanner wh = new Scanner(System.in);
            System.out.println("출발 날짜를 입력하시오.");
            time = "20251219"; //input.nextLine().trim();

            // 7. 동적인 URL만들기
//            String site2 = """
//                 https://apis.data.go.kr/1613000/DmstcFlightNvgInfoService/getFlightOpratInfoList?serviceKey=95d004f80e5f641cb3df926b60abeb9b1d77f057987c0e6de346c3490afd6bbc&pageNo=1&numOfRows=10&_type=json&depAirportId=${depKey}&arrAirportId=${arrKey}&depPlandTime=${time}
//                 """.replace("${depKey}", depKey).replace("${arrKey}", arrKey).replace("${time}", time);

            String site2 = """
                    https://apis.data.go.kr/1613000/DmstcFlightNvgInfoService/getFlightOpratInfoList?serviceKey=95d004f80e5f641cb3df926b60abeb9b1d77f057987c0e6de346c3490afd6bbc&pageNo=1&numOfRows=10&_type=json&depAirportId=NAARKJJ&arrAirportId=NAARKPC&depPlandTime=20251219
                    """;

            System.out.println(site2);
            // 8. 항공 스케줄 다운 - HttpURLConnection 호출

            URL url2 = new URL(site2);
            HttpsURLConnection conn2 = (HttpsURLConnection) url2.openConnection();

            conn2.setRequestMethod("GET");

            Scanner sc2 = new Scanner(conn2.getInputStream());
            String json2 = "";

            while (sc2.hasNextLine()) {
                String line = sc2.nextLine();
                json2 = json2 + line;
            }
            System.out.println(json2);
            System.out.println();

            // 9. AirInfo로 파싱
            PortInfo portInfo = gson.fromJson(json2, PortInfo.class);
            List<PortInfo.Response.Body.Items.Item> port = portInfo.getResponse().getBody().getItems().getItem();

            // 10. 항공스케쥴 이쁘게 전체 출력.
            System.out.println("\n===== 항공 스케줄 =====");

            for (PortInfo.Response.Body.Items.Item p : port) {
                System.out.println("항공사: " + p.getAirlineNm());
                System.out.println("편명: " + p.getVihicleId());
                System.out.println("출발시간: " + p.getDepPlandTime());
                System.out.println("도착시간: " + p.getArrPlandTime());
                System.out.println("--------------------");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }







    }
}
