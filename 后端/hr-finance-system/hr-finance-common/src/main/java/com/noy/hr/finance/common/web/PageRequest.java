package com.noy.hr.finance.common.web;

import lombok.Data;

@Data
public class PageRequest {
    private int page = 1;
    private int size = 10;
    private String sortBy;
    private String order; // asc/desc
}