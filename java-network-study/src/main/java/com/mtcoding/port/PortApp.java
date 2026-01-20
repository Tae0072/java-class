package com.mtcoding.port;

import com.google.gson.Gson;

import java.util.HashMap;
import java.util.List;


public class PortApp {
    public static void main(String[] args) {

        try {
            //1. 공항 정보 다운로드 v
            PortRepository repo = new PortRepository();
            String portJson = repo.download("https://apis.data.go.kr/1613000/DmstcFlightNvgInfoService/getArprtList?serviceKey=95d004f80e5f641cb3df926b60abeb9b1d77f057987c0e6de346c3490afd6bbc&_type=json");
            //System.out.println("디버깅확인");

            //2. PortDTO에 파싱 v
            Gson gson = new Gson();
            PortDTO port = gson.fromJson(portJson, PortDTO.class);
            //System.out.println("디버깅확인 2");

            //3. HashMap에 옮기기 - 여기 담아놔야 꺼내기 쉬움 v
            List<PortDTO.Item> list = port.getResponse().getBody().getItems().getItem();//리스트의 아이탬을 리턴
            HashMap<String, String> map = new HashMap<>();
            for (PortDTO.Item item : list) {
                String key = item.getAirportNm(); //무안
                String value = item.getAirportId(); //NAARJKB
                map.put(key, value);
            }
            //System.out.println("디버깅확인 3");
            //map.put("무안","NAARJKB");
            //map.put("광주","NAARKJJ");

            //4. 출발지(김해), 목적지(김포), 출발시간 (20251220) 를 키보드로 입력받기.
            String dep = "김해";
            String arr = "김포";
            String time = "20251220";
            //System.out.println("디버깅확인 4");


            //5. 헤시해서 김해 ->value, 김포 -> value v
            String depId = map.get(dep);
            String arrId = map.get(arr);
            //System.out.println("디버깅확인 5");

            //6. 항공스케줄 주소 만들기  v
            String site = "https://apis.data.go.kr/1613000/DmstcFlightNvgInfoService/getFlightOpratInfoList?serviceKey=95d004f80e5f641cb3df926b60abeb9b1d77f057987c0e6de346c3490afd6bbc&pageNo=1&numOfRows=10&_type=json&depAirportId="+depId+"&arrAirportId="+arrId+"&depPlandTime="+time;

            //System.out.println("디버깅확인 6");

            //7. 항공스케줄 ScheduleJson에 파싱  v
            String scheduleJson = repo.download(site);
            //System.out.println("디버깅확인 7");

            //8. ScheduleDTO에 파싱 v
            ScheduleDTO schedule = gson.fromJson(scheduleJson, ScheduleDTO.class);

            //System.out.println("디버깅확인 8");

            //9. 항공 스케줄 출력

            List<ScheduleDTO.Item> list2 = schedule.getResponse().getBody().getItems().getItem();
            for (ScheduleDTO.Item item : list2){

                if (item.getEconomyCharge() == null) {
                    System.out.println("항공권이 없습니다.");
                    System.out.println();
                    continue;
                }
                System.out.println("출발지 : "+item.getDepAirportNm());
                System.out.println("도착지 : "+item.getArrAirportNm());
                System.out.println("출발시간 : "+item.getDepPlandTime());
                System.out.println("도착시간 : "+item.getArrPlandTime());
                System.out.println("이코노미 가격 : "+item.getEconomyCharge());
                System.out.println();
            }

            //System.out.println("디버깅확인 9");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
