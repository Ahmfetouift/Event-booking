package tn.iit.eventbooking.gateway;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import org.springframework.core.annotation.Order;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.server.*;
import reactor.core.publisher.Mono;

@Component
@Order(-2)
public class GatewayErrorHandler implements WebExceptionHandler {
    public Mono<Void> handle(ServerWebExchange ex, Throwable t) {
        int code = t instanceof ResponseStatusException r ? r.getStatusCode().value() : 503;
        HttpStatus s = HttpStatus.valueOf(code);
        String json = """
            {"timestamp":"%s","status":%d,"error":"%s","message":"%s","path":"%s"}"""
            .formatted(Instant.now(), code, s.getReasonPhrase(),
                code == 503 ? "Service unavailable" : s.getReasonPhrase(),
                ex.getRequest().getPath().value());
        var res = ex.getResponse();
        res.setStatusCode(s);
        res.getHeaders().setContentType(MediaType.APPLICATION_JSON);
        return res.writeWith(Mono.just(res.bufferFactory().wrap(json.getBytes(StandardCharsets.UTF_8))));
    }
}
