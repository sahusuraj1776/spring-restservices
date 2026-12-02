package com.restservices.demo.hello;

// import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class HelloWorldController {

    // @GetMapping ("/hell0-world")
    @RequestMapping(method=RequestMethod.GET,path="/hello-world")
    public String getHelloWorld() {
        return "Hello World";
    }

    @GetMapping("user-details")
    public UserDetails getUserDetails() {
        return new UserDetails("Suraj","Sahu","Mumbai");
    }
    
}
