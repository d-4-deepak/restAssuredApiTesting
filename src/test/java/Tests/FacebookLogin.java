package Tests;


import org.testng.annotations.Test;

public class FacebookLogin {

    @Test(priority = 1)
    public void loginWithValidCred(){
        System.out.println("Login Successful");
    }
    @Test(priority = 2)
    public void loginWithInValidCred(){
        System.out.println("Login Failed");
    }
}
