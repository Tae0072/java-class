package com.mtcoding.ex10;

import com.solapi.shadow.retrofit2.Response;
import com.solapi.shadow.retrofit2.http.Body;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Data
public class Hello {
    private Response response;

    @Setter
    @Getter // 자동으로 만들어준다.
    public static class Response {
        private Header header;
        private Body body;

        @Setter
        @Getter
        public static class Header {
            private String resultCode;
            private String resultMsg;
        }

        @Setter
        @Getter
        public static class Body {
            private String dataType;
            private Items items;
            private Integer pageNo;
            private Integer numOfRows;
            private Integer totalCount;

            @Setter
            @Getter
            public static class Items {
                private List<Item> item;

                @Setter
                @Getter
                public static class Item {
                    private String baseDate;
                    private String baseTime;
                    private String category;
                    private Integer nx;
                    private Integer ny;
                    private String obsrValue;
                }
            }

        }
    }
}


