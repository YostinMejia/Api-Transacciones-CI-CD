package com.example.api_banco.exceptions;

import java.util.Date;
import java.util.List;
public record BaseExceptionResponse(int statusCode, Date date, List<String> message){}
