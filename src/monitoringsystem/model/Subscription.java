package monitoringsystem.model;

import monitoringsystem.notification.CommunicationChannel;

public class Subscription {
 
    private double frequency;
    private CommunicationChannel preferredChannel;
    private Website website;
    private User user;

    public Subscription(double frequency, CommunicationChannel preferredChannel, Website website, User user) {
        this.preferredChannel = preferredChannel;
        this.frequency = frequency;
        this.user = user;
        this.website = website;
    }

    public double getFrequency() {
        return frequency;
    }


    public CommunicationChannel getPreferredChannel() {
        return preferredChannel;
    }

    public User getUser(){
        return user;
    }

    public Website getWebsite(){
        return website;
    }

    public void setPreferredChannel(CommunicationChannel preferredChannel){
        this.preferredChannel = preferredChannel;
    }

    public void setFrequency(double frequency){
        this.frequency = frequency;
    }

    public void setUser(User user){
        this.user = user;
    }

    public void setWebsite(Website website){
        this.website = website;
    }


    public void  modifySubscription(double frequency, CommunicationChannel preferredChannel) {

        this.frequency = frequency;
        this.preferredChannel = preferredChannel;

        System.out.println("Subscription for " + user.getName() + " to website " + website.getUrl() + " was modified.");

        

    }

    public void cancelSubscription(){

        System.out.println("The subscription from " + user.getName() + " to website " + website.getUrl() + " was cancelled.");
    }
}