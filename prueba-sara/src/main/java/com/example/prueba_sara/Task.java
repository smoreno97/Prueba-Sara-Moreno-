package com.example.prueba_sara;

import jakarta.persistence.*; //JPA-Hibernate
import jakarta.validation.constraints.NotBlank; //validacion
import java.lang.annotation.Inherited;
import java.time.LocalDate; //Fecha 

//Base de datos H2
@Entity
public class Task{
  @Id 
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @NotBlank
  private String titulo; 

  private LocalDate fechaLimit; 
  private boolean done = false; //estado task

   //CONSTRUCTORES
  public Task() {}

  public Task(String titulo, LocalDate fechaLimit, boolean done){
	this.titulo = titulo; 
	this.fechaLimit = fechaLimit; 
	this.done = done;
  }

  //GETTERS 
  public Long getId() { return id; }
  public String getTitulo() { return titulo; }
  public LocalDate getFechaLimit() { return fechaLimit; }
  public boolean isDone() { return done; }
  
  //SETTERS
  public void setId(Long id) { this.id = id; }
  public void setTitulo(String titulo) {this.titulo = titulo; }
  public void setFechaLimit(LocalDate fechaLimit) { this.fechaLimit = fechaLimit; }

}
