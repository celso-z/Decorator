package decorator;

public class MobileNotification extends NotificationDecorator {

	public MobileNotification(Notification notification) {
		super(notification);
	}

	@Override
	public String getNomeProvider() {
		return "Samsung";
	}

	@Override
	public float getTempoTransmissao() {
		return 3.50f;
	}

	
}
