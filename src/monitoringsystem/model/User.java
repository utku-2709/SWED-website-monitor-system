package monitoringsystem.model;

public class User{

    private String name;
    private String email;
    private String telephoneNumber;

    public User(String name, String email, String telephoneNumber) {

        this.name = name;
        this.email = email;
        this.telephoneNumber = telephoneNumber;
    }

    public String getName(){
        return name;
    }

    public String getEmail(){
        return email;
    }

    public String getTelephoneNumber(){
        return telephoneNumber;
    }

    public void requestSubscription(String url){

        System.out.println(name + " requested a subscription for " + url);
    }

}   