package models;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import entities.Curso;

public class CursoModel {
	public void create(Curso curso) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("gestao-cursos-jpa");
		EntityManager em = emf.createEntityManager();

		try {
			System.out.println("Iniciando a transação");
			em.getTransaction().begin();
			em.persist(curso);
			em.getTransaction().commit();
			System.out.println("Curso criado com sucesso !!!");
		} catch (Exception e) {
			em.close();
			System.err.println("Erro ao criar um Curso !!!" + e.getMessage());
		} finally {
			em.close();
			System.out.println("Finalizando a transação");
		}
	}

	public Curso findById(Long id) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("gestao-cursos-jpa");
		EntityManager em = emf.createEntityManager();

		try {
			System.out.println("Iniciando a transação");
			Curso curso = em.find(Curso.class, id);
			System.out.println("Curso recuperado com sucesso !!!");
			return curso;
		} catch (Exception e) {
			em.close();
			System.err.println("Erro ao recuperar um curso !!!" + e.getMessage());
			return null;
		} finally {
			em.close();
			System.out.println("Finalizando a transação");
		}
	}

	public List<Curso> findAll() {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("gestao-cursos-jpa");
		EntityManager em = emf.createEntityManager();

		try {
			System.out.println("Iniciando a transação");
			List<Curso> cursos = em.createQuery("Select a from Curso a").getResultList();
			System.out.println("Cursos recuperados com sucesso !!!");
			return cursos;
		} catch (Exception e) {
			em.close();
			System.err.println("Erro ao recuperar cursos !!!" + e.getMessage());
			return null;
		} finally {
			em.close();
			System.out.println("Finalizando a transação");
		}
	}

	public void update(Curso curso) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("gestao-cursos-jpa");
		EntityManager em = emf.createEntityManager();

		try {
			System.out.println("Iniciando a transação");
			em.getTransaction().begin();
			em.persist(curso);
			em.getTransaction().commit();
			System.out.println("Curso atualizado com sucesso !!!");
		} catch (Exception e) {
			em.close();
			System.err.println("Erro ao atualizar um curso !!!" + e.getMessage());
		} finally {
			em.close();
			System.out.println("Finalizando a transação");
		}
	}

	public void delete(Curso curso) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("gestao-cursos-jpa");
		EntityManager em = emf.createEntityManager();

		try {
			System.out.println("Iniciando a transação");
			em.getTransaction().begin();
			em.remove(curso);
			em.getTransaction().commit();
			System.out.println("Curso deletado com sucesso !!!");
		} catch (Exception e) {
			em.close();
			System.err.println("Erro ao deletar um curso !!!" + e.getMessage());
		} finally {
			em.close();
			System.out.println("Finalizando a transação");
		}
	}
}
