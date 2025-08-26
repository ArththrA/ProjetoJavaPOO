package br.edu.ifpr.todo.todo.model;

import java.util.*;
import jakarta.persistence.*;

@Entity
public class Tarefa {
    
    @Id 
    @GeneratedValue
    private int id;

    private String nome;
    private String descricao;
    private Status status;
    private Date dataCriacao;
    private Date dataPrazo;


    
    
    public Tarefa(int id, String nome, String descricao, Status status, Date dataCriacao, Date dataPrazo) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.status = status;
        this.dataCriacao = dataCriacao;
        this.dataPrazo = dataPrazo;
    }

    public Tarefa() {
    }



    
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getDescricao() {
        return descricao;
    }
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    public Status getStatus() {
        return status;
    }
    public void setStatus(Status status) {
        this.status = status;
    }
    public Date getDataCriacao() {
        return dataCriacao;
    }
    public void setDataCriacao(Date dataCriacao) {
        this.dataCriacao = dataCriacao;
    }
    public Date getDataPrazo() {
        return dataPrazo;
    }
    public void setDataPrazo(Date dataPrazo) {
        this.dataPrazo = dataPrazo;
    }

}
