package models;

import enums.Cargo;

public record Item(String nome, int numero, int votos, double percValidos, double percTotal, Cargo cargo) {
    @Override
    public String toString() { //uso do toString no código conforme orientação
        return String.format("Nº %-6d | %-18s | %5d votos | %.2f%% válidos | %.2f%% total | %s",
                numero, nome, votos, percValidos, percTotal, cargo);
    }
}