package com.hemanthjangam.tasktracker.prac.dto;

import com.hemanthjangam.tasktracker.prac.entity.Status;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@AllArgsConstructor
@Getter
@Setter
public class CreateTaskRequestDTO {
    private String description;
    private Status status;
}
