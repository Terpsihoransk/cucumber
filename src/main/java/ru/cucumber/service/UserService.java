package ru.cucumber.service;

import ru.cucumber.dto.ReqResUserResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserService {

    private static final String REQ_RES_API_URL = "https://reqres.in/api/users";

    private final RestTemplate restTemplate;

    public ReqResUserResponse getUsersInfo() {
        log.info("Выполнение запроса к внешнему API: {}", REQ_RES_API_URL);

        try {
            ReqResUserResponse response = restTemplate.getForObject(REQ_RES_API_URL, ReqResUserResponse.class);
            log.info("Успешно получены данные: {}", response);
            return response;
        } catch (Exception e) {
            log.error("Ошибка при запросе к внешнему API: {}", e.getMessage());
            throw new RuntimeException("Не удалось получить данные из внешнего сервиса", e);
        }
    }
}