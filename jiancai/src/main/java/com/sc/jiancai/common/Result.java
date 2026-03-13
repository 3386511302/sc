package com.sc.jiancai.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Result {

    private Integer code;
    private String msg;
    private Long total;
    private Object data;

    public static Result success(Long total, Object data) {
        return new Result(200, "success", total, data);
    }
    public static Result success() {
        return new Result(200, "success", null, null);
    }
    public static Result success(Object data) {
        return new Result(200, "success", null, data);
    }
    public static Result error(String msg) {
        return new Result(500, msg, null, null);
    }
}
