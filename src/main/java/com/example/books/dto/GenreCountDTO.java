package com.example.books.dto;

public class GenreCountDTO {
    private String genero;
    private Long cantidad;

    public GenreCountDTO(String genero, Long cantidad) {
        this.genero = genero;
        this.cantidad = cantidad;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public Long getCantidad() {
        return cantidad;
    }

    public void setCantidad(Long cantidad) {
        this.cantidad = cantidad;
    }
}

