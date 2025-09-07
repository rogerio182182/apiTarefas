package com.rogerio.apiTarefas.Model;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name="TAREFA")
public class Tarefa extends AbstractEntity<Long> {

	
	@NotBlank(message= "O nome da tarefa e obrigatorio")
	@Size(min=2, max=100, message="o nome deve conter no minimo{min} e no maximo {max} caractere")
    @Column(name="nome", nullable=false, length= 100)
    private String nome;

	@NotNull(message= "o campo de data e obrigatorio")
    @Column(name="data_entrega", nullable=false, columnDefinition="DATE")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate dataEntrega;
    
    @Column(name="responsavel", nullable=false, length= 100)
    private String responsavel;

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
		return "Tarefa [nome=" + nome + ", dataEntrega=" + dataEntrega + ", responsavel=" + responsavel
				+ "]";
	}

	
}
