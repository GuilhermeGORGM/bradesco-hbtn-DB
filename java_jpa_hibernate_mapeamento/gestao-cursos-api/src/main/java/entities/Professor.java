package entities;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;

@Entity
public class Professor {
	@Id
	private long id;
	private String nomeCompleto;
	private String matricula;
	private String email;
	@OneToMany
	@JoinColumn(name = "professor_id")
	private List<Curso> cursos;

}
