package org.example;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class HelloController {

    @GetMapping("/merhaba")
    public String merhabaDe() {
        return "Merhaba, ben çalışıyorum!";
    }
}
