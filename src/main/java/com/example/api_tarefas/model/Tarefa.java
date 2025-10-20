package com.example.api_tarefas.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDate;

@Entity
@Table(name = "tarefas")
public class Tarefa {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, length = 200)
  private String nome;

  @Column(name = "data_entrega", nullable = false)
  @JsonFormat(pattern = "dd/MM/yyyy")
  private LocalDate dataEntrega;

  @Column(nullable = false, length = 100)
  private String responsavel;

  public Tarefa() {
  }

  public Tarefa(String nome, LocalDate dataEntrega, String responsavel) {
    this.nome = nome;
    this.dataEntrega = dataEntrega;
    this.responsavel = responsavel;
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getNome() {
    return nome;
  }

  public void setNome(String nome) {
    this.nome = nome;
  }

  public LocalDate getDataEntrega() {
    return dataEntrega;
  }

  public void setDataEntrega(LocalDate dataEntrega) {
    this.dataEntrega = dataEntrega;
  }

  public String getResponsavel() {
    return responsavel;
  }

  public void setResponsavel(String responsavel) {
    this.responsavel = responsavel;
  }

  @Override
  public String toString() {
    return "Tarefa{" +
        "id=" + id +
        ", nome='" + nome + '\'' +
        ", dataEntrega=" + dataEntrega +
        ", responsavel='" + responsavel + '\'' +
        '}';
  }
}