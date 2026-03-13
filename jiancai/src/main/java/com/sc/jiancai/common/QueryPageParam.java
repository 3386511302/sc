package com.sc.jiancai.common;

import lombok.Data;

import java.util.HashMap;

@Data
public class QueryPageParam {

    private Integer pageNo;
    private Integer pageSize;

    private HashMap param=new HashMap();

}
