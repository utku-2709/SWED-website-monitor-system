package monitoringsystem.notification;

public class Notification {

    private String message;
    private String createdAt;


    public Notification(String message, String createdAt) {
        this.message = message;
        this.createdAt = createdAt;
    }

    public String getMessage() {
        return message;
    } 

    public String getCreatedAt() {
        return createdAt;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }



}       