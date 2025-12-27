package ngtronghao.spring_micro_ecommerce_app.orderservice.handler;

import java.util.Map;

public record ErrorResponse(
        Map<String, String> errors
) {
}
