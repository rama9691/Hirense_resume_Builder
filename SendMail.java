package in.scalive.mailapp;

import java.util.Properties;

import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

class MyAuthenticator extends Authenticator{
    private String username,password;
    public MyAuthenticator(String username,String password){
        this.username=username;
        this.password=password;
    }
    @Override
    protected PasswordAuthentication getPasswordAuthentication() {
        PasswordAuthentication pwdAuth=new PasswordAuthentication(this.username,this.password);        
        return pwdAuth;
    }
}



public class SendMail {
	public static void main(String[] args) {
		final String username = "demomailing192@gmail.com";
        final String password = "mgkw yzni necr qkaa";
        
        Properties prop = new Properties();
	    prop.put("mail.smtp.host", "smtp.gmail.com");
       prop.put("mail.smtp.port", "465");
       prop.put("mail.smtp.auth", "true");
       prop.put("mail.smtp.socketFactory.port", "465");
       prop.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
       
       MyAuthenticator auth=new MyAuthenticator(username,password );
       Session sess=Session.getInstance(prop,auth);
       
        Message message=new MimeMessage(sess);
        try {
        InternetAddress []addr=InternetAddress.parse("rp3670496@gmail.com");
        message.setRecipients(Message.RecipientType.TO, addr);
        message.setSubject("Hello From Ramakant");
        message.setText("Learning Java Project");
        Transport.send(message);
        System.out.println("Mail sent successfully!");        
        
        }catch(Exception ex) {
        	System.out.println("Error in mail:"+ex);
        }


	}

}
