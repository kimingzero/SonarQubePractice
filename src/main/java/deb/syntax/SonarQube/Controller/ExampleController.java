package deb.syntax.SonarQube.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ExampleController {

    @GetMapping("/test")
    public String test() {
        // 잠재적 NullPointerException 위험
        String text = null;
        System.out.println(text.length());

        // 하드코딩된 비밀번호 (보안 취약점)
        String password = "1234";

        // 불필요한 if문 (코드 스멜)
        if (true) {
            return "이 코드는 항상 실행됩니다. Password=" + password;
        }

        return "정상 동작";
    }
}
