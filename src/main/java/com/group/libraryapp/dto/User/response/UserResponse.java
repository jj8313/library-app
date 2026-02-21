package com.group.libraryapp.dto.User.response;

public class UserResponse {

private long id;
private String name;
private int age;

    public UserResponse(long id, String name, int age) {
        this.name = name;
        this.id = id;
        this.age = age;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}
