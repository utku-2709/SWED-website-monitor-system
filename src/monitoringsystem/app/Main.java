package monitoringsystem.app;

import monitoringsystem.model.Subscription;
import monitoringsystem.model.User;
import monitoringsystem.model.Website;
import monitoringsystem.notification.CommunicationChannel;
import monitoringsystem.notification.Notification;
import monitoringsystem.service.WebsiteMonitor;

public class Main {

    public static void main(String[] args) {

        User user = new User("Utku", "utku@hotmail.com", "0176 90823401");
        Website website = new Website("amazon.de", "10:00");
        CommunicationChannel channel = new CommunicationChannel("Email");
        Subscription subscription = new Subscription(24, channel, website, user);
        Notification notification = new Notification("Website was updated.", "14:00");
        WebsiteMonitor monitor = new WebsiteMonitor();
        user.requestSubscription(website.getUrl());
        monitor.subscribe(website);
        monitor.checkUpdate(website);
        monitor.sendNotification(user, notification, subscription);
        subscription.modifySubscription(12, channel);
        subscription.cancelSubscription();
    }
}