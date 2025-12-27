package ngtronghao.spring_micro_ecommerce_app.notificationservice.service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import ngtronghao.spring_micro_ecommerce_app.notificationservice.api.dto.Order;
import ngtronghao.spring_micro_ecommerce_app.notificationservice.api.dto.Payment;
import ngtronghao.spring_micro_ecommerce_app.notificationservice.service.helper.EmailTemplates;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmailService {
    @Value("${app.mail.from}")
    private String fromEmail;

    private final JavaMailSender mailSender;
    private final SpringTemplateEngine templateEngine;

    @Async
    public void sendPaymentSuccessEmail(Payment payment) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper =
                    new MimeMessageHelper(message, MimeMessageHelper.MULTIPART_MODE_RELATED, StandardCharsets.UTF_8.name());

            final String templateName = EmailTemplates.PAYMENT_SUCCESS_TEMPLATE.getTemplateFileName();
            helper.setFrom(fromEmail);
            helper.setTo(payment.customerEmail());
            helper.setSubject(EmailTemplates.PAYMENT_SUCCESS_TEMPLATE.getSubject());

            Map<String,Object> vars = new HashMap<>();
            vars.put("customerFirstName", payment.customerFirstName());
            vars.put("customerLastName", payment.customerLastName());
            vars.put("orderReference", payment.orderReference());
            vars.put("totalAmount", payment.totalAmount());

            var context = new Context();
            context.setVariables(vars);

            String htmlContent = templateEngine.process(templateName, context);
            helper.setText(htmlContent, true);
            mailSender.send(message);
        } catch (MessagingException e) {
            log.error(e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }

    @Async
    public void sendOrderCreatedEmail(Order order) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper =
                    new MimeMessageHelper(message, MimeMessageHelper.MULTIPART_MODE_RELATED, StandardCharsets.UTF_8.name());

            final String templateName = EmailTemplates.ORDER_CREATED_TEMPLATE.getTemplateFileName();
            helper.setFrom(fromEmail);
            helper.setTo(order.customer().email());
            helper.setSubject(EmailTemplates.ORDER_CREATED_TEMPLATE.getSubject());

            Map<String,Object> vars = new HashMap<>();
            vars.put("customerFirstName", order.customer().firstName());
            vars.put("customerLastName", order.customer().lastName());
            vars.put("orderReference", order.orderReference());

            var context = new Context();
            context.setVariables(vars);

            String htmlContent = templateEngine.process(templateName, context);
            helper.setText(htmlContent, true);
            mailSender.send(message);
        } catch (MessagingException e) {
            log.error(e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }
}
