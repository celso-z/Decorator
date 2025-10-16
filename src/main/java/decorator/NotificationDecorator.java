package decorator;

public abstract class NotificationDecorator implements Notification {
	private Notification notification;
	
	public NotificationDecorator(Notification notification) {
		this.notification = notification;
	}

	public Notification getNotification() {
		return notification;
	}

	public void setNotification(Notification notification) {
		this.notification = notification;
	}
	
	public abstract String getNomeProvider();
	public abstract float getTempoTransmissao();

	@Override
	public float getLatencia() {
		return this.notification.getLatencia() + this.getTempoTransmissao();
	}

	@Override
	public String getConteudo() {
		return this.getNomeProvider() + " " + this.notification.getConteudo();
	}

}
