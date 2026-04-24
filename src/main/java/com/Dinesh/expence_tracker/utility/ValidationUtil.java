package com.Dinesh.expence_tracker.utility;

import com.Dinesh.expence_tracker.model.UserInfoDto;
import org.springframework.stereotype.Component;
import java.util.regex.Pattern;

@Component
public class ValidationUtil {

    public static Boolean ValidateUser(UserInfoDto userInfoDto){
        return validatEmail(userInfoDto.getEmail()) &&
                validatePassword(userInfoDto.getPassword()) &&
                validateUsername(userInfoDto.getUsername());
    }


    private static Boolean validatEmail(String email){
        return Pattern.compile("^(.+)@(\\S+)$")
                .matcher(email)
                .matches();
    }

    private static Boolean validatePassword(String password){
        return Pattern.compile("^(?=.*?[0-9])(?=.*?[^\\w\\s]).{8,}$")
                .matcher(password)
                .matches();
    }

    private static Boolean validateUsername(String username){
        return Pattern.compile("^[\\\\p{L} .'-]+$")
                .matcher(username)
                .matches();
    }



}
