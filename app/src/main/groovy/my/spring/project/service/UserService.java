package my.spring.project.service;

import my.spring.project.bean.UserConfig;
import org.junit.jupiter.api.Order;

public class UserService{

    UserConfig userConfig;

    public UserService(UserConfig userConfig){
        this.userConfig = userConfig;
    }


}
