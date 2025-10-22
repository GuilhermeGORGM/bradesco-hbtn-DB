package entities;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.OneToOne;

@Entity
public class Curso {
	@Id
	private long id;
	private String nome;
	private String sigla;
	@OneToOne
	@JoinColumn(name = "curso_id")
	private MaterialCurso material;
	@ManyToMany
	@JoinTable(name = "aluno_curso", joinColumns = @JoinColumn(name = "aluno_id"), inverseJoinColumns = @JoinColumn(name = "curso_id"))
	private List<Aluno> alunos;
}
