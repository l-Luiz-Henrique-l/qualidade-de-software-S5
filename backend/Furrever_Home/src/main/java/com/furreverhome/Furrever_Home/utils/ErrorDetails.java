package com.furreverhome.Furrever_Home.utils;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ErrorDetails {

    private Date date;

    private String message;

    private String requestDescription;
}
