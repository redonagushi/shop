package com.sda.shopzilla.shopzilla.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter @Setter
public class AddItemRequest {
    protected UUID id;
    protected Integer quantity;
    protected String returnUrl;
    protected boolean clear = false;
}
