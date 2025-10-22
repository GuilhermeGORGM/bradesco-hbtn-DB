package entities;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class MaterialCurso {
	@Id
	private long id;
	private String url;
}
