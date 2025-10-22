package entities;

import java.sql.Date;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Endereco {
	@Id
	private long id;
	private String logradouro;
	private String endereco;
	private String numero;
	private String bairro;
	private String cidade;
	private String estado;
	private Integer cep;
}
