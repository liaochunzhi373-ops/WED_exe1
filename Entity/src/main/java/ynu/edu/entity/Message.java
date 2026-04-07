package ynu.edu.entity;

import lombok.Data;

@Data
public class Message {
    private String packageId;
    private String status;
    private String msg;
    private String sendStatus;
}