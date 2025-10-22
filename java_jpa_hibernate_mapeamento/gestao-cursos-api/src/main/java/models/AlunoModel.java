package models;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import entities.Aluno;

public class AlunoModel {

	public AlunoModel() {
		super();
		// TODO Auto-generated constructor stub
	}

	public void create(Aluno aluno) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("gestao-cursos-jpa");
		EntityManager em = emf.createEntityManager();

		try {
			System.out.println("Iniciando a transação");
			em.getTransaction().begin();
			em.persist(aluno);
			em.getTransaction().commit();
			System.out.println("Aluno criado com sucesso !!!");
		} catch (Exception e) {
			em.close();
			System.err.println("Erro ao criar um aluno !!!" + e.getMessage());
		} finally {
			em.close();
			System.out.println("Finalizando a transação");
		}
	}

	public Aluno findById(Long id) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("gestao-cursos-jpa");
		EntityManager em = emf.createEntityManager();

		try {
			System.out.println("Iniciando a transação");
			Aluno aluno = em.find(Aluno.class, id);
			System.out.println("Aluno recuperado com sucesso !!!");
			return aluno;
		} catch (Exception e) {
			em.close();
			System.err.println("Erro ao recuperar um aluno !!!" + e.getMessage());
			return null;
		} finally {
			em.close();
			System.out.println("Finalizando a transação");
		}
	}

	public List<Aluno> findAll() {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("gestao-cursos-jpa");
		EntityManager em = emf.createEntityManager();

		try {
			System.out.println("Iniciando a transação");
			List<Aluno> alunos = em.createQuery("Select a from Aluno a").getResultList();
			System.out.println("Alunos recuperados com sucesso !!!");
			return alunos;
		} catch (Exception e) {
			em.close();
			System.err.println("Erro ao recuperar alunos !!!" + e.getMessage());
			return null;
		} finally {
			em.close();
			System.out.println("Finalizando a transação");
		}
	}

	public void update(Aluno aluno) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("gestao-cursos-jpa");
		EntityManager em = emf.createEntityManager();

		try {
			System.out.println("Iniciando a transação");
			em.getTransaction().begin();
			em.persist(aluno);
			em.getTransaction().commit();
			System.out.println("Aluno atualizado com sucesso !!!");
		} catch (Exception e) {
			em.close();
			System.err.println("Erro ao atualizar um aluno !!!" + e.getMessage());
		} finally {
			em.close();
			System.out.println("Finalizando a transação");
		}
	}

	public void delete(Aluno aluno) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("gestao-cursos-jpa");
		EntityManager em = emf.createEntityManager();

		try {
			System.out.println("Iniciando a transação");
			em.getTransaction().begin();
			em.remove(aluno);
			em.getTransaction().commit();
			System.out.println("Aluno deletado com sucesso !!!");
		} catch (Exception e) {
			em.close();
			System.err.println("Erro ao deletar um aluno !!!" + e.getMessage());
		} finally {
			em.close();
			System.out.println("Finalizando a transação");
		}
	}
}
