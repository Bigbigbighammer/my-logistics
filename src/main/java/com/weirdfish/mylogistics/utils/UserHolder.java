package com.weirdfish.mylogistics.utils;
import com.weirdfish.mylogistics.domain.dto.UserDTO;

// 保存当前线程的用户
public class UserHolder {
    private static final ThreadLocal<UserDTO> tl = new ThreadLocal<>();

    public static void saveUser(UserDTO user){
        tl.set(user);
    }

    public static UserDTO getUser(){
        return tl.get();
    }

    public static void removeUser(){
        tl.remove();
    }
}
