package co.edu.eci.preparcialService.controller;
import co.edu.eci.preparcialService.service.MathService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class MathController{

    
    private MathService mathService;

    public MathController(MathService mathService) {
        this.mathService = mathService;
    }


    @GetMapping("/pell")
    public ResponseEntity<List<Long>> Pell(@RequestParam("value") int value){
        return ResponseEntity.ok(mathService.obtenerNumeros(value));
    }

}