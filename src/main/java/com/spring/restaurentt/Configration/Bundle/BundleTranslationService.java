package com.spring.restaurentt.Configration.Bundle;

import com.spring.restaurentt.controller.vm.ExceptionVm.BundleMessage;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.context.support.ResourceBundleMessageSource;
import org.springframework.stereotype.Component;

import java.util.Locale;

@Component
     public class BundleTranslationService {

    private static ResourceBundleMessageSource messageSource;

    public BundleTranslationService(ResourceBundleMessageSource messageSource) {
        this.messageSource = messageSource;
    }

    // to ar and en
    public static BundleMessage getBundleMessageInEnglishAndArabic(String key) {
        return new BundleMessage(
                messageSource.getMessage(key, null, new Locale("ar")),
                messageSource.getMessage(key, null, new Locale("en"))
        );
    }

    // لم نأخذ اللغة من headers أو من الـ PRISMA
    public static String getBundleMessage(String key) {
        return messageSource.getMessage(key, null, LocaleContextHolder.getLocale());
    }
    }



