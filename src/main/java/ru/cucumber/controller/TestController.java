package ru.cucumber.controller;

import ru.cucumber.dto.ReqResUserResponse;
import ru.cucumber.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
@Slf4j
public class TestController {

    private final UserService userService;

    @GetMapping("/test")
    public ResponseEntity<ReqResUserResponse> getTestData() {
        log.info("Получен запрос на /api/v1/test");
        ReqResUserResponse response = userService.getUsersInfo();
        return ResponseEntity.ok(response);
    }
}