package services;

public class SMSNotification extends NotificationService {
	
    private String phoneNumber;

	public SMSNotification(String message, String phoneNumber) {
		super(message);
		this.phoneNumber = phoneNumber;
	}

	@Override
	public void sendNotification() {
        System.out.println("Sending SMS to " + phoneNumber + ": " + message);


	}

}
