package com.HolaMundo.ejemplo.HolaMundo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class Controller {
@GetMapping("/hola")
public String holamundo() {
    return "funciono aeaeaeaeaea/////////////////////////////////////////////////////////////////////////////////////////////////////////////////";
}
}