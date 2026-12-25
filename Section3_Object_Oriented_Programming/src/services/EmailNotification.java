package services;

public class EmailNotification extends NotificationService{
	
    private String email;

	public EmailNotification(String message, String email) {
		super(message);
		this.email = email;
	}

	@Override
	public void sendNotification() {
		System.out.println("Sending email to " + email + ": " + message);
		
	}

}
