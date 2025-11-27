package com.vladimirbabin.github.async_spring_practice.adapters.in.web;

import com.vladimirbabin.github.async_spring_practice.application.config.GlobalExceptionHandler;
import com.vladimirbabin.github.async_spring_practice.application.ports.in.TradeCalculationUseCase;
import com.vladimirbabin.github.async_spring_practice.application.service.observability.SchedulerMonitoringService;
import com.vladimirbabin.github.async_spring_practice.domain.dto.TradeCalculationDto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.WebFluxTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpStatus;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Flux;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.BDDAssertions.then;
import static org.mockito.BDDMockito.given;

@WebFluxTest(controllers = TradeDashboardController.class)
@Import(GlobalExceptionHandler.class)
@DisplayName("TradeDashboardController")
class TradeDashboardControllerTest {

    private static final String TRADE_CALCULATIONS_URL = "/api/v1/dashboards/trade-calculations";

    private static final Long TRADE_1_ID = 1L;
    private static final BigDecimal TRADE_1_GP = new BigDecimal("1000.50");
    private static final BigDecimal TRADE_1_COG = new BigDecimal("1500.25");
    private static final BigDecimal TRADE_1_BALANCE = new BigDecimal("500.00");
    private static final Long TRADE_2_ID = 2L;
    private static final BigDecimal TRADE_2_GP = new BigDecimal("2000.00");
    private static final BigDecimal TRADE_2_COG = new BigDecimal("1250.75");
    private static final BigDecimal TRADE_2_BALANCE = new BigDecimal("-250.50");

    @Autowired
    private WebTestClient webTestClient;

    @MockBean
    private TradeCalculationUseCase tradeCalculationUseCase;

    @MockBean
    private SchedulerMonitoringService schedulerMonitoringService;

    @Nested
    @DisplayName("GET /api/v1/dashboards/trade-calculations")
    class GetTradeCalculations {

        @Test
        @DisplayName("returns 200 OK with a list of trade calculations when data is available")
        void shouldReturnOkWithCalculations_WhenDataExists() {
            // given
            List<TradeCalculationDto> dtos = createTradeCalculationDtos();
            given(tradeCalculationUseCase.getTradeCalculations())
                    .willReturn(Flux.fromIterable(dtos));

            // when
            // then
            webTestClient.get()
                    .uri(TRADE_CALCULATIONS_URL)
                    .exchange()
                    .expectStatus().isOk()
                    .expectBodyList(TradeCalculationDto.class)
                    .value(resultList -> {
                        then(resultList).hasSize(2);
                        then(resultList.get(0)).satisfies(dto -> {
                            then(dto.getTradeId()).isEqualTo(TRADE_1_ID);
                            then(dto.getGrossProfit()).isEqualTo(TRADE_1_GP);
                            then(dto.getCostOfGoods()).isEqualTo(TRADE_1_COG);
                            then(dto.getBalance()).isEqualTo(TRADE_1_BALANCE);
                        });
                        then(resultList.get(1)).satisfies(dto -> {
                            then(dto.getTradeId()).isEqualTo(TRADE_2_ID);
                            then(dto.getGrossProfit()).isEqualTo(TRADE_2_GP);
                            then(dto.getCostOfGoods()).isEqualTo(TRADE_2_COG);
                            then(dto.getBalance()).isEqualTo(TRADE_2_BALANCE);
                        });
                    });
        }

        @Test
        @DisplayName("returns 200 OK with an empty list when no trade data is available")
        void shouldReturnOkWithEmptyList_WhenNoDataExists() {
            // given
            given(tradeCalculationUseCase.getTradeCalculations())
                    .willReturn(Flux.empty());

            // when + then
            webTestClient.get()
                    .uri(TRADE_CALCULATIONS_URL)
                    .exchange()
                    .expectStatus().isOk()
                    .expectBodyList(TradeCalculationDto.class)
                    .value(resultList -> then(resultList).isEmpty());
        }

        @Test
        @DisplayName("returns 500 Internal Server Error when the use case emits an error")
        void shouldReturnInternalServerError_WhenUseCaseFails() {
            // given
            String errorMessage = "Internal service error";
            given(tradeCalculationUseCase.getTradeCalculations())
                    .willReturn(Flux.error(new RuntimeException(errorMessage)));

            // when
            // then
            webTestClient.get()
                    .uri(TRADE_CALCULATIONS_URL)
                    .exchange()
                    .expectStatus().isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR)
                    .expectBody()
                    .jsonPath("$.status").isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR.value())
                    .jsonPath("$.error").isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase())
                    .jsonPath("$.message").isEqualTo("An unexpected internal server error occurred. Please contact the support team.")
                    .jsonPath("$.path").isEqualTo(TRADE_CALCULATIONS_URL);
        }
    }

    private List<TradeCalculationDto> createTradeCalculationDtos() {
        TradeCalculationDto dto1 = TradeCalculationDto.builder()
                .tradeId(TRADE_1_ID)
                .grossProfit(TRADE_1_GP)
                .costOfGoods(TRADE_1_COG)
                .balance(TRADE_1_BALANCE)
                .build();
        TradeCalculationDto dto2 = TradeCalculationDto.builder()
                .tradeId(TRADE_2_ID)
                .grossProfit(TRADE_2_GP)
                .costOfGoods(TRADE_2_COG)
                .balance(TRADE_2_BALANCE)
                .build();
        return List.of(dto1, dto2);
    }
}
