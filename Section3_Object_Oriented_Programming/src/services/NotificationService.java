package services;

public abstract class NotificationService {
	
    protected String message;

	public NotificationService(String message) {
		this.message = message;
	}
    
	public abstract void sendNotification();


}
