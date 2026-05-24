package monitoringsystem.notification;



public class CommunicationChannel {

    private String channelType;


    public CommunicationChannel(String channelType){

        this.channelType = channelType;
    }

    public String getChannelType() {
        return channelType;
    }

    public void setChannelType(String channelType) {
        this.channelType = channelType;
    }    
}