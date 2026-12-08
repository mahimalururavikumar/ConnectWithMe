package connect.with.me.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class greeting {

    @GetMapping("/")
    public String greet()
    {
        return "Hello , Welcome Back";
    }

}
