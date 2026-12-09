package com.justco.mm.user;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * 描述: user
 *
 * @author w.dehi
 */
@RestController
@RequestMapping("/user")
public class UserController {

    @GetMapping("/id/{id}")
    public Map<String, Object> id(@PathVariable Long id) {
        return new HashMap<>() {
            {
                put("id", id);
                put("name", "w.dehi");
            }
        };
    }
}
