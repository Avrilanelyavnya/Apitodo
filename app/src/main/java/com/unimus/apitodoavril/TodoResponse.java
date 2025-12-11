package com.unimus.apitodoavril;

import java.util.List;

public class TodoResponse {
    boolean status;
    List<com.unimus.apitodoavril.Todo> data;

    public  List<com.unimus.apitodoavril.Todo> getData(){
        return data;
    }
}
