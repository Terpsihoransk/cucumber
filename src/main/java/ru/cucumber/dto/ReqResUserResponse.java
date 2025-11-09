package ru.cucumber.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class ReqResUserResponse {
    @JsonProperty("страница")
    private Integer page;

    @JsonProperty("на_страницу")
    private Integer perPage;

    @JsonProperty("всего")
    private Integer total;

    @JsonProperty("всего_страниц")
    private Integer totalPages;
}