package com.example.hello.service;

import org.springframework.stereotype.Service;

/**
 * 练习：把「业务逻辑」从 Controller 挪到这里。
 * Service 层只管干活（算数据、查库、拼结果），不碰 HTTP 请求和响应。
 */
@Service
public class HelloService {

    // 这里放一个方法，返回那句打招呼的话。
    // 对照你前端：这就是一个 tool 函数，Controller 调用它拿结果。
    public String buildMessage() {
        return "Hello from Java 21 + Spring Boot!";
    }
}
