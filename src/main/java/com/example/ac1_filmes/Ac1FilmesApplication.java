package com.example.ac1_filmes;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.ac1_filmes.models.Diretor;
import com.example.ac1_filmes.models.Filme;
import com.example.ac1_filmes.repositories.DiretorRepository;
import com.example.ac1_filmes.repositories.FilmeRepository;

@SpringBootApplication
public class Ac1FilmesApplication {

    @Bean
    public CommandLineRunner init(
            @Autowired FilmeRepository filmeRepository,
            @Autowired DiretorRepository diretorRepository
    ) {
        return args -> {

            System.out.println("INSERINDO OS DIRETORES");
            Diretor d1 = new Diretor(null, "Quentin Tarantino", null);
            Diretor d2 = new Diretor(null, "Christopher Nolan", null);
            d1 = diretorRepository.save(d1);
            d2 = diretorRepository.save(d2);

            System.out.println("INSERINDO OS FILMES");
            Filme f1 = new Filme(null, "Bastardos Inglórios", 153, d1);
            Filme f2 = new Filme(null, "Django Livre", 165, d1);
            Filme f3 = new Filme(null, "Batman Begins", 140, d2);
            Filme f4 = new Filme(null, "Batman: O Cavaleiro das Trevas", 152, d2);
            f1 = filmeRepository.save(f1);
            f2 = filmeRepository.save(f2);
            f3 = filmeRepository.save(f3);
            f4 = filmeRepository.save(f4);

            Integer duracao = 140;
            List<Filme> filmesDuracaoMaior = filmeRepository.findByDuracaoGreaterThan(duracao);
            System.out.println("FILMES COM DURAÇÃO MAIOR QUE 140 MINUTOS ENCONTRADOS");
            filmesDuracaoMaior.forEach(System.out::println);

            List<Filme> filmesDuracaoMenor = filmeRepository.findByDuracaoLessThanEqual(duracao);
            System.out.println("FILMES COM DURAÇÃO MENOR OU IGUAL A 140 MINUTOS ENCONTRADOS");
            filmesDuracaoMenor.forEach(System.out::println);

            List<Filme> filmes = filmeRepository.findByTituloLike("Batman%");
            System.out.println("FILMES ENCONTRADOS");
            filmes.stream().map(Filme::getTitulo).forEach(System.out::println);

            List<Diretor> diretor = diretorRepository.findByNomeLike("Quentin%");
            System.out.println("DIRETORES ENCONTRADOS");
            diretor.stream().map(Diretor::getNome).forEach(System.out::println);

            Diretor d = diretorRepository.findDiretorFetchFilmes((long) 1);
            d.getFilmes().forEach(f -> System.out.println(f.getTitulo()));
            System.out.println(d.getFilmes().size() + " filmes");
        };
    }

    public static void main(String[] args) {
        SpringApplication.run(Ac1FilmesApplication.class, args);
    }
}
