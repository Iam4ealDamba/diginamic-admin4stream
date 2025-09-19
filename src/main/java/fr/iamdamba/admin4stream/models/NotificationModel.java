package fr.iamdamba.admin4stream.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NotificationModel {
    private String type;   // FILM, SHOW, MEMBER
    private String message;
    private LocalDateTime createdAt;
}
