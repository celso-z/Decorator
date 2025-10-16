package decorator;

public class SMSNotification implements Notification {
	
	private float latencia;

	public SMSNotification() {
	}

	public SMSNotification(float latencia) {
		super();
		this.latencia = latencia;
	}

	public void setLatencia(float latencia) {
		this.latencia = latencia;
	}

	@Override
	public float getLatencia() {
		return latencia;
	}

	@Override
	public String getConteudo() {
		return "Notification sent!";
	}

}
