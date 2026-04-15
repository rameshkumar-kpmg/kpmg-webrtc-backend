package com.webrtc.model.dto;

import com.fasterxml.jackson.databind.JsonNode;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
@ToString
public class SignalMessageDto {

    private String type; // offer, answer, ice, join, leave
    private String roomId;
    private String sender;
    private String target; // IMPORTANT (kis user ko bhejna hai)
    private Object data;

}
