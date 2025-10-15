package com.sample.hexagonal.infra.inputadapter.http;

import com.sample.hexagonal.application.port.input.PaymentUseCase;
import com.sample.hexagonal.domain.model.Payment;
import com.sample.hexagonal.domain.model.PaymentProvider;
import com.sample.hexagonal.domain.model.PaymentRequest;
import com.sample.hexagonal.domain.model.PaymentResponse;
import com.sample.hexagonal.infra.inputadapter.http.dto.PaymentDto;
import com.sample.hexagonal.infra.inputadapter.http.dto.PaymentRequestDTO;
import com.sample.hexagonal.infra.inputadapter.http.dto.PaymentResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payment")
@RequiredArgsConstructor
@Validated
public class PaymentController {

    private final PaymentUseCase paymentUseCase;

    @PostMapping("/process")
    public ResponseEntity<PaymentResponseDTO> process(@RequestBody PaymentRequestDTO requestDto) {

        PaymentRequest request = new PaymentRequest(
                requestDto.userId(),
                requestDto.amount(),
                requestDto.provider()
        );

        PaymentResponse response = paymentUseCase.processPayment(request);

        PaymentResponseDTO responseDto = new PaymentResponseDTO(
                response.transactionId(),
                response.status(),
                response.message()
        );

        return ResponseEntity.ok(responseDto);
    }

    @GetMapping("/provider/{provider}")
    public ResponseEntity<Page<PaymentDto>> getByProvider(@PathVariable String provider,
                                                          @PageableDefault(size = 5, sort = "id") Pageable pageable) {
        Page<Payment> page = paymentUseCase.findByProvider(provider, pageable);
        Page<PaymentDto> dtoPage = page.map(p -> new PaymentDto(p.id(), p.provider(), p.amount(), p.status()));
        return ResponseEntity.ok(dtoPage);
    }

    @GetMapping
    public ResponseEntity<Page<PaymentDto>> getAllPayments(@PageableDefault(size = 5, sort = "id") Pageable pageable) {
        Page<Payment> page = paymentUseCase.findAllPayments(pageable);
        Page<PaymentDto> dtoPage = page.map(p -> new PaymentDto(p.id(), p.provider(), p.amount(), p.status()));
        return ResponseEntity.ok(dtoPage);
    }
}
