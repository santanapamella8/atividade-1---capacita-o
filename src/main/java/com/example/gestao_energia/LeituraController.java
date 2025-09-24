package com.example.gestao_energia;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/leituras")
public class LeituraController {

    @GetMapping
    public String getLeitura(@RequestParam(defaultValue = "Desconhecido") String cliente,
                             @RequestParam(defaultValue = "0") double consumo) {
        return "Cliente: " + cliente + " | Consumo: " + consumo + " kWh";
    }
}
