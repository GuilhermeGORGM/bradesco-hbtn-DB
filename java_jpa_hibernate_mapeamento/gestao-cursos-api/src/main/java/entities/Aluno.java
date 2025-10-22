package entities;

import java.util.Date;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToMany;
import javax.persistence.OneToMany;

@Entity
public class Aluno {

	@Id
	@GeneratedValue
	private long id;
	private String nomeCompleto;
	private String matricula;
	private Date nascimento;
	private String email;
	@OneToMany
	@JoinColumn(name = "aluno_id")
	private List<Endereco> enderecos;
	@OneToMany
	@JoinColumn(name = "aluno_id")
	private List<Telefone> telefones;
	@ManyToMany(mappedBy = "alunos")
	private List<Curso> cursos;

	public Aluno() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Aluno(String nomeCompleto, String matricula, Date nascimento, String email) {
		super();
		this.nomeCompleto = nomeCompleto;
		this.matricula = matricula;
		this.nascimento = nascimento;
		this.email = email;
	}

	@Override
	public String toString() {
		return id + nomeCompleto + matricula + nascimento + email;
	}

}
