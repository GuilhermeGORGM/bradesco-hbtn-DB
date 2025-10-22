package demo;

import java.util.Date;

import entities.Aluno;
import models.AlunoModel;

public class GestaoCursosMain {

	public static void main(String[] args) {
		AlunoModel aluno = new AlunoModel();
		aluno.create(new Aluno("Guilherme Gomes", "1433", new Date(), "email@"));
		Aluno alunoById = aluno.findById((long) 1);
		System.out.println(alunoById);
	}

}
