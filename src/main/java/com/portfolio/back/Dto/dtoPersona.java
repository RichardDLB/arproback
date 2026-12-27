package com.portfolio.back.Dto;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;

public class dtoPersona {

    @NotBlank(message = "El nombre es obligatorio")
    private String nombrePersona;
    @NotBlank(message = "El apellido es obligatorio")
    private String apellidoPersona;
    @NotBlank(message = "La profesión es obligatoria")
    private String profesionPersona;
    @NotBlank(message = "La imagen de banner es obligatoria")
    private String imgBannerPersona;
    @NotBlank(message = "La imagen de perfil es obligatoria")
    private String imgPerfilPersona;
    @NotBlank(message = "El email es obligatorio")
    @Email(message = "El email no tiene un formato válido")
    private String emailPersona;
    @NotBlank(message = "El texto de presentación es obligatorio")
    private String texPrePersona;

    public dtoPersona() {
    }

    public dtoPersona(String nombrePersona, String apellidoPersona, String profesionPersona, String imgBannerPersona, String imgPerfilPersona, String emailPersona, String texPrePersona) {
        this.nombrePersona = nombrePersona;
        this.apellidoPersona = apellidoPersona;
        this.profesionPersona = profesionPersona;
        this.imgBannerPersona = imgBannerPersona;
        this.imgPerfilPersona = imgPerfilPersona;
        this.emailPersona = emailPersona;
        this.texPrePersona = texPrePersona;
    }

    public String getNombrePersona() {
        return nombrePersona;
    }

    public void setNombrePersona(String nombrePersona) {
        this.nombrePersona = nombrePersona;
    }

    public String getApellidoPersona() {
        return apellidoPersona;
    }

    public void setApellidoPersona(String apellidoPersona) {
        this.apellidoPersona = apellidoPersona;
    }

    public String getProfesionPersona() {
        return profesionPersona;
    }

    public void setProfesionPersona(String profesionPersona) {
        this.profesionPersona = profesionPersona;
    }

    public String getImgBannerPersona() {
        return imgBannerPersona;
    }

    public void setImgBannerPersona(String imgBannerPersona) {
        this.imgBannerPersona = imgBannerPersona;
    }

    public String getImgPerfilPersona() {
        return imgPerfilPersona;
    }

    public void setImgPerfilPersona(String imgPerfilPersona) {
        this.imgPerfilPersona = imgPerfilPersona;
    }

    public String getEmailPersona() {
        return emailPersona;
    }

    public void setEmailPersona(String emailPersona) {
        this.emailPersona = emailPersona;
    }

    public String getTexPrePersona() {
        return texPrePersona;
    }

    public void setTexPrePersona(String texPrePersona) {
        this.texPrePersona = texPrePersona;
    }

    @Override
    public String toString() {
        return "dtoPersona{" + "nombrePersona=" + nombrePersona + ", apellidoPersona=" + apellidoPersona + ", profesionPersona=" + profesionPersona + ", imgBannerPersona=" + imgBannerPersona + ", imgPerfilPersona=" + imgPerfilPersona + ", emailPersona=" + emailPersona + ", texPrePersona=" + texPrePersona + '}';
    }

    
}
