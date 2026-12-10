package com.restservices.demo.hello;

// import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.Locale;

import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.context.support.ResourceBundleMessageSource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;


@RestController
public class HelloWorldController {

    private final ResourceBundleMessageSource messageSource;

    

    public HelloWorldController(ResourceBundleMessageSource messageSource) {
        this.messageSource = messageSource;
    }

    // @GetMapping ("/hell0-world")
    @RequestMapping(method=RequestMethod.GET,path="/hello-world")
    public String getHelloWorld() {
        return "Hello World";
    }

    @GetMapping("user-details")
    public UserDetails getUserDetails() {
        return new UserDetails("Suraj","Sahu","Mumbai");
    }
    
    @GetMapping("/hello-int")
    public String getMessagesInI18NFormat(@RequestHeader(name = "Accept-Language",required = false) String locale){
        return messageSource.getMessage("label.hello",null, new Locale(locale));
    }

    @GetMapping("/hello-int2")
    public String getMessagesInI18NFormat2(){
        return messageSource.getMessage("label.hello",null, LocaleContextHolder.getLocale());
    }
}
