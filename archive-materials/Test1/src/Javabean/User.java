package Javabean;

public class User {
   // private int id;
    private String username;
    private String password; // 注意：实际开发中密码应该是加密的
    private String usertel;

    private String userAge;

    private String userSex;

    private String userdata;

    private String userbasixinfo;

    public User(String username, String password, String usertel,String userSex,String userAge,String userdata, String userbasixinfo) {
        this.username = username;
        this.password = password;
        this.usertel = usertel;
        this.userAge = userAge;
        this.userSex = userSex;
        this.userdata = userdata;
        this.userbasixinfo = userbasixinfo;
    }

    public User() {
    }


    public void setUsername(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPassword() {
        return password;
    }

    public void setUserSex(String userSex) {
        this.userSex = userSex;
    }

    public String getUserSex() {
        return userSex;
    }

    public String getUserAge() {
        return userAge;
    }

    public void setUserAge(String userAge) {
        this.userAge = userAge;
    }

    public void setUsertel(String usertel) {
        this.usertel = usertel;
    }

    public String getUsertel() {
        return usertel;
    }

    public void setUserdata(String userdata) {
        this.userdata = userdata;
    }

    public String getUserdata() {
        return userdata;
    }

    public void setUserbasixinfo(String userbasixinfo) {
        this.userbasixinfo = userbasixinfo;
    }

    public String getUserbasixinfo() {
        return userbasixinfo;
    }
    // ... 其他属性

    // getter和setter方法
}