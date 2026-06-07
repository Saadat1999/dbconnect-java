package com.bootcamp.dbconnect.model.dto;

import lombok.Builder;

@Builder
public record StudentDto(Integer id, String name, String surname) {
}
