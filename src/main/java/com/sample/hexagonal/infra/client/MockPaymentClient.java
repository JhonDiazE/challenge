package com.sample.hexagonal.infra.client;

import com.sample.hexagonal.application.port.output.PaymentClientPort;
import com.sample.hexagonal.domain.model.PaymentResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.Random;
import java.util.UUID;

@Slf4j
@Component
public class MockPaymentClient implements PaymentClientPort {

    private final Random random = new Random();

    @Override
    public PaymentResponse executePayment(double amount, String userId) {

        // Simulamos dos servicios externos (PTS y CencoPay)
        Mono<String> ptsMono = Mono.fromCallable(() -> simulatePtsResponse(userId, amount))
                .delayElement(Duration.ofMillis(300 + random.nextInt(500)));

        Mono<String> cencopayMono = Mono.fromCallable(() -> simulateCencoPayResponse(userId, amount))
                .delayElement(Duration.ofMillis(300 + random.nextInt(600)));

        // Combinamos las respuestas y determinamos el resultado final
        String result = Mono.zip(ptsMono, cencopayMono)
                .map(tuple -> determineOverallStatus(tuple.getT1(), tuple.getT2()))
                .block();

        log.info("Simulated payment result for user {}: {}", userId, result);

        return new PaymentResponse(
                UUID.randomUUID().toString(),
                result,
                "Mocked payment finished for user %s with result: %s".formatted(userId, result)
        );
    }

    private String simulatePtsResponse(String userId, double amount) {
        if (amount > 500) {
            log.warn("PTS simulated failure for user {}", userId);
            return "PTS_FAIL";
        }
        return "PTS_OK";
    }

    private String simulateCencoPayResponse(String userId, double amount) {
        if (userId.startsWith("ERR")) {
            log.warn("CencoPay simulated failure for user {}", userId);
            return "CENCOPAY_FAIL";
        }
        return "CENCOPAY_OK";
    }

    /**
     * 🔹 Evalúa el resultado combinado de ambos servicios
     */
    private String determineOverallStatus(String pts, String cencoPay) {
        boolean ptsOk = pts.endsWith("OK");
        boolean cencoOk = cencoPay.endsWith("OK");

        if (ptsOk && cencoOk) {
            return "SUCCESS";
        } else if (!ptsOk && !cencoOk) {
            return "NO_OK";
        } else {
            return "PARTIAL_SUCCESS";
        }
    }
}
