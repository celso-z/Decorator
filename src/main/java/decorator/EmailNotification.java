package decorator;

public class EmailNotification implements Notification {

	private float latencia;
	
	@Override
	public float getLatencia() {
		return latencia;
	}

	public EmailNotification(float latencia) {
		super();
		this.latencia = latencia;
	}

	public void setLatencia(float latencia) {
		this.latencia = latencia;
	}

	public EmailNotification() {
		super();
	}

	@Override
	public String getConteudo() {
		return "E-mail was sent through SMTP";
	}

}
