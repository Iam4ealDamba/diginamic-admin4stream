package fr.iamdamba.admin4stream.models;

import org.json.JSONObject;

public class ResponseModel {
    private Integer code;
    private String message;
    private Object data;

    public ResponseModel(Integer code, String message, Object data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    // ------------------
    // Getter
    // ------------------
    
    public Integer getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    public Object getData() {
        return data;
    }

    // ------------------
    // Setter
    // ------------------

    public void setCode(Integer code) {
        this.code = code;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setData(Object data) {
        this.data = data;
    }

    @Override
    public String toString() {
        JSONObject json = new JSONObject();
        json.put("code", code);
        json.put("message", message);
        json.put("data", data);

        return json.toString();
    }
}
