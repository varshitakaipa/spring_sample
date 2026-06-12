package com.training.spring_sample.controller.vo;

import java.util.Objects;

public class UserVO {
    private String name;
    private int id;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "UserVO{" +
                "name='" + name + '\'' +
                ", id=" + id +
                '}';
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        UserVO userDto = (UserVO) o;
        return id == userDto.id && Objects.equals(name, userDto.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, id);
    }

    public UserVO(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public UserVO() {
    }
}
