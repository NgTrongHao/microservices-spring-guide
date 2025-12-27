package ngtronghao.spring_micro_ecommerce_app.notificationservice.service.helper;

import lombok.Getter;

public enum EmailTemplates {
    PAYMENT_SUCCESS_TEMPLATE("payment-success-template.html", "Your payment was successful!"),
    ORDER_CREATED_TEMPLATE("order-created-template.html", "Your order has been created!");

    @Getter
    private final String templateFileName;
    @Getter
    private final String subject;

    EmailTemplates(String templateFileName, String subject) {
        this.templateFileName = templateFileName;
        this.subject = subject;
    }
}
