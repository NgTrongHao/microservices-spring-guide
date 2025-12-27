package ngtronghao.spring_micro_ecommerce_app.productservice.handler;

import java.util.Map;

public record ErrorResponse(
        Map<String, String> errors
) {
}
