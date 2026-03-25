package co.edu.eci.preparcialProxy.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import co.edu.eci.preparcialProxy.service.HttpService;

@RestController
public class ProxyController {

    private HttpService httpService;

    public ProxyController(@Autowired HttpService httpService) {
        this.httpService = httpService;
    }

    @GetMapping("/pell")
    public ResponseEntity<List<Long>> square(@RequestParam("value") String value) {
        return ResponseEntity.ok(httpService.getResult(value));
    }

}