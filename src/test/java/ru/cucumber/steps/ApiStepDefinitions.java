package ru.cucumber.steps;

import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.client.WireMock;
import io.cucumber.java.Before;
import io.cucumber.java.ru.Дано;
import io.cucumber.java.ru.Когда;
import io.cucumber.java.ru.То;
import io.cucumber.java.ru.Тогда;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.ResponseEntity;
import ru.cucumber.dto.ReqResUserResponse;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.junit.jupiter.api.Assertions.*;

public class ApiStepDefinitions {

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private WireMockServer wireMockServer;

    private ResponseEntity<ReqResUserResponse> response;

    @Before
    public void setUp() {
        wireMockServer.resetAll();
    }

    @Дано("внешнее API возвращает успешный ответ с данными пользователей")
    public void external_api_returns_success_response() {
        String mockResponse = """
            {
                "страница": 1,
                "на_страницу": 6,
                "всего": 12,
                "всего_страниц": 2
            }
            """;

        wireMockServer.stubFor(
                get(urlEqualTo("/api/users"))
                        .willReturn(aResponse()
                                .withStatus(200)
                                .withHeader("Content-Type", "application/json")
                                .withBody(mockResponse))
        );
    }

    @Когда("я выполняю GET запрос к {string}")
    public void i_execute_get_request_to(String endpoint) {
        this.response = restTemplate.getForEntity(endpoint, ReqResUserResponse.class);
    }

    @Тогда("статус код должен быть {int}")
    public void status_code_should_be(Integer expectedStatusCode) {
        assertEquals(expectedStatusCode, response.getStatusCodeValue());
    }

    @То("в ответе должно быть поле {string} со значением {int}")
    public void response_should_have_field_with_value(String fieldName, Integer expectedValue) {
        ReqResUserResponse body = response.getBody();
        assertNotNull(body, "Тело ответа не должно быть null");

        switch (fieldName) {
            case "страница":
                assertEquals(expectedValue, body.getPage());
                break;
            case "на_страницу":
                assertEquals(expectedValue, body.getPerPage());
                break;
            case "всего":
                assertEquals(expectedValue, body.getTotal());
                break;
            case "всего_страниц":
                assertEquals(expectedValue, body.getTotalPages());
                break;
            default:
                fail("Неизвестное поле: " + fieldName);
        }
    }

    @Тогда("ответ должен содержать корректные данные о пользователях")
    public void response_should_contain_correct_user_data() {
        ReqResUserResponse body = response.getBody();
        assertNotNull(body, "Тело ответа не должно быть null");

        assertAll("Проверка всех полей ответа",
                () -> assertEquals(1, body.getPage()),
                () -> assertEquals(6, body.getPerPage()),
                () -> assertEquals(12, body.getTotal()),
                () -> assertEquals(2, body.getTotalPages())
        );
    }
}