package com.practica_programada.controller;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class ControladorGlobal {

    @ModelAttribute("fechaHoraHeader")
    public String fechaHoraHeader() {
        LocalDateTime ahora = LocalDateTime.now();
        Locale locale = LocaleContextHolder.getLocale();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE dd HH:mm", locale);
        return ahora.format(formatter);
    }
}