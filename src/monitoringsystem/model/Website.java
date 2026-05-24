package monitoringsystem.model;

public class Website{

    private String url;
    private String lastUpdate;

    public Website(String url, String lastUpdate) {
        this.url = url;
        this.lastUpdate = lastUpdate;

    }

    public String getUrl() {
        return url;
    }

    public String getLastUpdate() {
        return lastUpdate;
    }

    public void setLastUpdate(String lastUpdate) {
        this.lastUpdate = lastUpdate;
    }
}