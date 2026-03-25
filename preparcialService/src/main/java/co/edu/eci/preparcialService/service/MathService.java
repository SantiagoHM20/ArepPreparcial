package co.edu.eci.preparcialService.service;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;



@Service
public class MathService {

    public ArrayList<Long> obtenerNumeros(int n){
        ArrayList<Long> pellNumbers = new ArrayList<>();

        for(int i = 0; i < n; i++){
            pellNumbers.add(CalcularPell(i));
        }
        return pellNumbers;

    }

    public Long CalcularPell(int n){

        if(n <= 1){
            return (long) n;
        }
        return 2* CalcularPell(n - 1) + CalcularPell(n - 2);
    } 
}