package ngtronghao.spring_micro_ecommerce_app.orderservice.service.helpers;

public class OrderReferenceGenerate {
    public static String generateOrderReference() {
        // Example: 251128-17JVY9CT (yyMMdd-7CHAR)
        String datePart = java.time.LocalDate.now().format(java.time.format.DateTimeFormatter.ofPattern("yyMMdd"));
        String randomPart = java.util.UUID.randomUUID().toString().replace("-", "").substring(0, 7).toUpperCase();
        return datePart + "-" + randomPart;
    }
}
