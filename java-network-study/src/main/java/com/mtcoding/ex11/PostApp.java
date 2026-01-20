package com.mtcoding.ex11;

import com.google.gson.Gson;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
class Post {//같은패키지여서 사용가능
    private Integer userId;
    private Integer id;
    private String title;
    private String body;
}

//Gson라이브러리 작동 방법.
//1. Post객체를 new -> 다음 생성자를 new란다.
//2. Post 객체에 setter를 호출한다.

public class PostApp {
    public static void main(String[] args) {
        String json = """
                {
                "userId": 1,
                "id": 1,
                "title": "sunt aut facere repellat provident occaecati excepturi optio reprehenderit",
                "body": "quia et suscipit suscipit recusandae consequuntur expedita et cum reprehenderit molestiae ut ut quas totam nostrum rerum est autem sunt rem eveniet architecto"
                }
                """;
        //System.out.println(Post.class);

        Gson gson = new Gson();
        Post p = gson.fromJson(json, Post.class);
        //System.out.println("뭐든 입력. 디버그용");

    }
}
