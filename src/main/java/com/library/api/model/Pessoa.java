package com.library.api.model;

import java.time.LocalDate;
import java.time.Period;

public class Pessoa {
    private long id;
    private String nome;
    private LocalDate dataNascimento;
    private String morada;

    public int calcularIdade(){
        int idade = Period.between(dataNascimento, LocalDate.now()).getYears();
        return idade;
    }



    
}