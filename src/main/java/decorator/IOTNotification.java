package decorator;

public class IOTNotification extends NotificationDecorator {

	public IOTNotification(Notification notification) {
		super(notification);
	}

	@Override
	public String getNomeProvider() {
		return "ESP-32";
	}

	@Override
	public float getTempoTransmissao() {
		return 15.0f;
	}

}
