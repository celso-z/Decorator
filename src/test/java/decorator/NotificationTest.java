package decorator;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class NotificationTest {

	 @Test
	 void deveRetornarLatenciaNotification() {
	     Notification notification = new SMSNotification(1000.0f);
	     assertEquals(1000.0f, notification.getLatencia());
	 }
	 
	 @Test
	 void deveRetornarLatenciaMobile() {
		 Notification notification = new MobileNotification(new SMSNotification(1000.0f));
		 assertEquals(1003.5f, notification.getLatencia());
	 }

	 @Test
	 void deveRetornarLatenciaIOT() {
		 Notification notification = new IOTNotification(new SMSNotification(1000.0f));
		 assertEquals(1015.0f, notification.getLatencia());
	 }
	 @Test
	 void deveRetornarConteudoNotification() {
		 Notification notification = new SMSNotification();
		 assertEquals("Notification sent!", notification.getConteudo());
	 }
	 @Test
	 void deveRetornarConteudoMobile() {
		 Notification notification = new MobileNotification(new SMSNotification(1000.0f));
		 assertEquals("Samsung Notification sent!", notification.getConteudo());
	 }
	 @Test
	 void deveRetornarConteudoIOT() {
		 Notification notification = new IOTNotification(new SMSNotification(1000.0f));
		 assertEquals("ESP-32 Notification sent!", notification.getConteudo());
	 }

}
