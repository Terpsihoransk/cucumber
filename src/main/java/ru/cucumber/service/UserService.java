package ru.cucumber.service;

import ru.cucumber.dto.ReqResUserResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserService {

    @Value("${external.api.url:https://reqres.in/api/users}")
    private String apiUrl;

    private final RestTemplate restTemplate;

    public ReqResUserResponse getUsersInfo() {
        log.info("Выполнение запроса к внешнему API: {}", apiUrl);

        try {
            ReqResUserResponse response = restTemplate.getForObject(apiUrl, ReqResUserResponse.class);
            log.info("Успешно получены данные: {}", response);
            return response;
        } catch (Exception e) {
            log.error("Ошибка при запросе к внешнему API: {}", e.getMessage());
            throw new RuntimeException("Не удалось получить данные из внешнего сервиса", e);
        }
    }
}