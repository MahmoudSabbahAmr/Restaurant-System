package com.spring.restaurentt.Configration.BundleConfig;

import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.context.support.ResourceBundleMessageSource;
import org.springframework.stereotype.Component;

import java.util.Locale;

@Component
public class BundleTranslatorService {

    private static ResourceBundleMessageSource resourceBundleMessageSource;




    public BundleTranslatorService(ResourceBundleMessageSource resourceBundleMessageSource) {
        BundleTranslatorService.resourceBundleMessageSource = resourceBundleMessageSource;
    }

    //يرجع عربي فقط او انجلش فقط
    public static BundleMessage getBundleMessageSingleLanguage(String key) {
        Locale locale = LocaleContextHolder.getLocale();
        String language = (locale != null && locale.getLanguage().equals("ar")) ? "ar" : "en";
        Locale effectiveLocale = new Locale(language);
        String message = resourceBundleMessageSource.getMessage(key, null, effectiveLocale);
        if (language.equals("ar")) {
            return new BundleMessage(message, null);
        } else {
            return new BundleMessage(null, message);
        }
    }


   //بترجع الاتنين
    public static BundleMessage getBundleMessageInEnglishAndArabic(String key) {
        return new BundleMessage(
                resourceBundleMessageSource.getMessage(key, null, new Locale("ar")),
                resourceBundleMessageSource.getMessage(key, null, new Locale("en"))

        );
    }
}
