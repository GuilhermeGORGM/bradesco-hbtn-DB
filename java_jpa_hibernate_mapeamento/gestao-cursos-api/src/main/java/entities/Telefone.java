package entities;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Telefone {
	@Id
	private long id;
	private String DDD;
	private String numero;
}
