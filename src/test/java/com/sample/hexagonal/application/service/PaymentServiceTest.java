package com.sample.hexagonal.application.service;

import com.sample.hexagonal.application.port.output.PaymentRepositoryPort;
import com.sample.hexagonal.application.service.strategy.EasyPaymentStrategy;
import com.sample.hexagonal.application.service.strategy.ParisPaymentStrategy;
import com.sample.hexagonal.domain.exceptions.StrategyNotFoundException;
import com.sample.hexagonal.domain.model.Payment;
import com.sample.hexagonal.domain.model.PaymentProvider;
import com.sample.hexagonal.domain.model.PaymentRequest;
import com.sample.hexagonal.domain.model.PaymentResponse;
import org.junit.jupiter.api.*;
import org.mockito.*;
import org.springframework.data.domain.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PaymentServiceTest {

    @Mock
    EasyPaymentStrategy easyStrategy;

    @Mock
    ParisPaymentStrategy parisStrategy;

    @Mock
    PaymentRepositoryPort paymentRepository;

    PaymentService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        service = new PaymentService(easyStrategy, parisStrategy, paymentRepository);
    }

    @Test
    void testProcessPayment_withEasyProvider_savesAndReturnsResponse() {
        PaymentRequest request = new PaymentRequest("user123", 100.0, PaymentProvider.EASY);
        PaymentResponse expectedResponse = new PaymentResponse("123", "SUCCESS", "OK");

        when(easyStrategy.pay(request)).thenReturn(expectedResponse);

        PaymentResponse actual = service.processPayment(request);

        assertEquals("SUCCESS", actual.status());
        verify(easyStrategy, times(1)).pay(request);
        verify(paymentRepository, times(1)).save(any(Payment.class));
    }

    @Test
    void testProcessPayment_withParisProvider_savesAndReturnsResponse() {
        PaymentRequest request = new PaymentRequest("usr567", 200.0, PaymentProvider.PARIS);
        PaymentResponse response = new PaymentResponse("abc", "OK", "Paris processed");

        when(parisStrategy.pay(request)).thenReturn(response);

        PaymentResponse result = service.processPayment(request);

        assertEquals("OK", result.status());
        verify(parisStrategy, times(1)).pay(request);
        verify(paymentRepository, times(1)).save(any(Payment.class));
    }

    @Test
    void testProcessPayment_whenNoStrategyFound_throwsException() {
        PaymentRequest request = new PaymentRequest("usr1", 50.0, PaymentProvider.valueOf("EASY"));
        PaymentService brokenService = new PaymentService(null, null, paymentRepository);

        assertThrows(StrategyNotFoundException.class, () ->
                brokenService.processPayment(request)
        );
    }

    @Test
    void testFindAllPayments_returnsPagedResults() {
        Pageable pageable = PageRequest.of(0, 2);
        Payment p1 = new Payment(1L, "EASY", 100.0, "SUCCESS");
        Payment p2 = new Payment(2L, "PARIS", 200.0, "OK");

        when(paymentRepository.findAll(pageable))
                .thenReturn(new PageImpl<>(List.of(p1, p2), pageable, 2));

        Page<Payment> result = service.findAllPayments(pageable);

        assertEquals(2, result.getContent().size());
        verify(paymentRepository, times(1)).findAll(pageable);
    }

    @Test
    void testFindByProvider_returnsFilteredResults() {
        Pageable pageable = PageRequest.of(0, 1);
        Payment p = new Payment(10L, "PARIS", 300.0, "OK");

        when(paymentRepository.findByProvider("PARIS", pageable))
                .thenReturn(new PageImpl<>(List.of(p), pageable, 1));

        Page<Payment> result = service.findByProvider("PARIS", pageable);

        assertEquals(1, result.getTotalElements());
        assertEquals("PARIS", result.getContent().get(0).provider());
        verify(paymentRepository, times(1)).findByProvider("PARIS", pageable);
    }
}
