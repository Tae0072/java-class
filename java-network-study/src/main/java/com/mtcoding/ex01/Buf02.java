package com.mtcoding.ex01;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class Buf02 {
    public static void main(String[] args) {
        //1. 바이트 스트림 연결
        InputStream in = System.in;
        //서로 다른 두 장치가 스트림이 연결되어 데이터를 저장하여 배열을 이루는것을 버퍼라고 한다.
        //불편한점 : 글자 하나씩 - 해결:(버퍼), 숫자를 문자로 캐스팅을 안해준다.- 해결:(char)
        //2. 배열을 가질 수 있고, 문자로 캐스팅 해줌.
        InputStreamReader ir = new InputStreamReader(in);
        char[] buf = new char[3];//버퍼

        try {
            ir.read(buf); // 키보드 입력 대기. \n 입력되기 전까지.

            for (char c : buf){
                System.out.println(c+",");
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
