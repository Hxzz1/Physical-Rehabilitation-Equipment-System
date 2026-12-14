class User{
    private int userID;
    private String name, email, password;
    
    User(int userID, String name, String email, String password){
        this.userID = userID;
        this.name = name;
        this.email = email;
        this.password = password;
    }

    public boolean login(int inputID, String inputPassword){
        if (inputID == userID  && this.password.equals(inputPassword)) {
            return true;
        }
        else{
            return false;
        }
    }

    public void updateProfile(String inputName, String inputPassword, String inputEmail){
        this.name = inputName;
        this.password = inputPassword;
        this.email = inputEmail;
    }

    public void logout(){
        System.out.println("Logged out");
    }

    public int getUserID() {
    return userID;
}

public String getName() {
    return name;
}

public String getEmail() {
    return email;
}
}