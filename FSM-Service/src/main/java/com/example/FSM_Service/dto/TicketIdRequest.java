package com.example.FSM_Service.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TicketIdRequest {
    @JsonProperty("TicketIdVisita")
    private String TicketIdVisita;
    
}
