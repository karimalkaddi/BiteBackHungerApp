package repository;

import java.util.Properties;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;

@Configuration
public class mailConfig {

    @Bean
    public JavaMailSender javaMailSender() {
        JavaMailSenderImpl mailSender = new JavaMailSenderImpl();
        mailSender.setHost("smtp.gmail.com");
        mailSender.setPort(587);
<<<<<<< Updated upstream
<<<<<<< Updated upstream
        mailSender.setUsername("sinclairrsn1@gmail.com");
        mailSender.setPassword("jspw ryec vlly mvbf");
=======
        mailSender.setUsername("bitebackhunger1@gmail.com");
        mailSender.setPassword("utto omvz osif wxdj");
>>>>>>> Stashed changes
=======
        mailSender.setUsername("bitebackhunger1@gmail.com");
        mailSender.setPassword("utto omvz osif wxdj");
>>>>>>> Stashed changes

        Properties properties = mailSender.getJavaMailProperties();
        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.starttls.enable", "true");
        properties.put("mail.smtp.ssl.trust", "smtp.gmail.com");

        return mailSender;
    }
}
