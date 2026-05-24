package monitoringsystem.service;

import monitoringsystem.model.Subscription;
import monitoringsystem.model.User;
import monitoringsystem.model.Website;
import monitoringsystem.notification.Notification;

public class WebsiteMonitor {

    public boolean checkUpdate(Website website) {

        System.out.println("Checking website: " + website.getUrl());

        return true;

    }

    public void subscribe(Website website) {

        System.out.println("Subscribed to website: " + website.getUrl());

    }

    public void sendNotification(User user, Notification notification, Subscription subscription) {

    System.out.println("Notification sent to " + user.getName() + " via " + subscription.getPreferredChannel().getChannelType() + " every " + subscription.getFrequency() + " hours: " + notification.getMessage());
    }
}