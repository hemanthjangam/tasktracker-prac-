package com.hemanthjangam.tasktracker.prac.dto;

import com.hemanthjangam.tasktracker.prac.entity.Status;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;


@Data
@Getter
@Setter
@AllArgsConstructor
public class UpdateTaskDTO {
    private String description;
    private Status status;
}
