package com.testng;

import org.testng.annotations.DataProvider;

public class datasuply {
    @DataProvider (name="logindate")
public Object[][] getdate(){
    return new Object[][]{
        {"kavi","kavi@gmail.com","1234567890"},
        {"laki","djsgsdag@gmail.com","0987654321"},
        {"hari","sxkcsavvdti@gmail.com","465434567890"},
        {"uai","vsre@gmail.com","4567890trxdfgb"}
    };
}
}
