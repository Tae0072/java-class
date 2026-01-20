package com.mtcoding.port;

/**
 * https://apis.data.go.kr/1613000/DmstcFlightNvgInfoService/getFlightOpratInfoList?serviceKey=95d004f80e5f641cb3df926b60abeb9b1d77f057987c0e6de346c3490afd6bbc&pageNo=1&numOfRows=10&_type=json&depAirportId=NAARKJJ&arrAirportId=NAARKPC&depPlandTime=20251220
 */

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ScheduleDTO {

    private Response response;

    @Getter
    @Setter
    public static class Response {
        private Header header;
        private Body body;
    }

    @Getter
    @Setter
    public static class Header {
        private String resultCode;
        private String resultMsg;
    }

    @Getter
    @Setter
    public static class Body {
        private Items items;
        private Integer numOfRows;
        private Integer pageNo;
        private Integer totalCount;
    }

    @Getter
    @Setter
    public static class Items {
        private List<Item> item;
    }

    @Getter
    @Setter
    public static class Item {
        private String airlineNm;       // 항공사명
        private String arrAirportNm;    // 도착 공항
        private Long arrPlandTime;      // 도착 예정 시간
        private String depAirportNm;    // 출발 공항
        private Long depPlandTime;      // 출발 예정 시간
        private Integer economyCharge;
        private Integer prestigeCharge;
        private String vihicleId;       // 편명
    }
}
