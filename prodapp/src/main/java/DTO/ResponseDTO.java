package DTO;

public class ResponseDTO<T> {
private String msg;
private T body;

public  ResponseDTO(String msg, T body){
    this.msg = msg;
    this.body = body;
}
public  String getMsg(){
    return msg;
}
public T getBody(){
    return body;
}

}
