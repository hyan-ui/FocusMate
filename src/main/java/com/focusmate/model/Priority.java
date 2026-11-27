package com.focusmate.model;

public enum Priority {
    //优先级
    LOW("低"),MEDIUM("中"),HIGH("高");
    //LOW:低 MEDIUM:中 HIGH:高

    private final String desc;

    Priority(String txt){
        this.desc = txt;
    }

    public String getDesc(){
        return this.desc;
    }
}
