package com.mtcoding.ex11;

import com.google.gson.Gson;
import com.mtcoding.airplane.PortInfo;
import lombok.Getter;
import lombok.Setter;

import java.lang.reflect.Type;
import java.util.List;

@Setter
@Getter
class User {
    private Integer id;
    private String name;
    private String username;
    private String email;
    private String phone;
    private String website;
    private Company company;

    @Setter
    @Getter
    public static class Company {
        private String name;
        private String catchPhrase;
        private String bs;
    }
}

public class UserApp {
    public static void main(String[] args) {
        try {
            //1. 다운로드 (Repository에 다룬로드를 가저옴) v
            String json = Repository.download("https://jsonplaceholder.typicode.com/users/1"); //Repository를 리턴해서 가져옴.


            //2. 다운로드 디버깅(확인) v
            System.out.println();

            //3. User 클래스 완성하기 v

            //4. 오브젝트로 변환 (json -> User) - gson필요 v

            Gson gson = new Gson();
            User u = gson.fromJson(json, User.class);

            //5. 변환 확인(디버깅) v
            System.out.println();

            //6. 콘솔에 유저정보 출력
            System.out.println(u.getId());
            System.out.println(u.getName());
            System.out.println(u.getUsername());
            System.out.println(u.getEmail());
            System.out.println(u.getPhone());
            System.out.println(u.getWebsite());
            System.out.println(u.getCompany().getName());
            System.out.println(u.getCompany().getCatchPhrase());
            System.out.println(u.getCompany().getBs());


        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
