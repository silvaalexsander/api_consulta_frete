package com.example.desafio.DTO;

public class FreteDTO {
    
    private double ValorPAC;
    private double ValorSEDEX;
    private int PrazoPAC;
    private int PrazoSEDEX;

    // Default constructor
    public FreteDTO() {
    }

    // Constructor with parameters
    public FreteDTO(double valorPAC, double valorSEDEX, int prazoPAC, int prazoSEDEX) {
        this.ValorPAC = valorPAC;
        this.ValorSEDEX = valorSEDEX;
        this.PrazoPAC = prazoPAC;
        this.PrazoSEDEX = prazoSEDEX;
    }


    // Getters and Setters
    public double getValorPAC() {
        return ValorPAC;
    }

    public void setValorPAC(double valorPAC) {
        this.ValorPAC = valorPAC;
    }

    public double getValorSEDEX() {
        return ValorSEDEX;
    }

    public void setValorSEDEX(double valorSEDEX) {
        this.ValorSEDEX = valorSEDEX;
    }

    public int getPrazoPAC() {
        return PrazoPAC;
    }

    public void setPrazoPAC(int prazoPAC) {
        this.PrazoPAC = prazoPAC;
    }

    public int getPrazoSEDEX() {
        return PrazoSEDEX;
    }

    public void setPrazoSEDEX(int prazoSEDEX) {
        this.PrazoSEDEX = prazoSEDEX;
    }

}
