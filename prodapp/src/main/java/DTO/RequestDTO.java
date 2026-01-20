package DTO;

import java.util.Map;

public class RequestDTO {

    private String method;
    private Map<String, Integer> querystring;
    private Object body;

    public RequestDTO(String method,
                       Map<String, Integer> querystring,
                      Object body){
        this.method = method;
        this.querystring = querystring;
        this.body = body;
    }
    public String getMethod(){
        return method;
    }

    public Map<String, Integer> getQuerystring() {
        return querystring;
    }

    public Object getBody() {
        return body;
    }



}
