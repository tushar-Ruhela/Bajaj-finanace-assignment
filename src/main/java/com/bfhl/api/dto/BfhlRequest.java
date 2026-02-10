package com.bfhl.api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class BfhlRequest {

    private Integer fibonacci;

    private int[] prime;

    private int[] lcm;

    private int[] hcf;

    @JsonProperty("AI")
    private String AI;
}
