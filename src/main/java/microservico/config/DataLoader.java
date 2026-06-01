package microservico.config;

import java.io.BufferedReader;
import java.io.InputStreamReader;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import microservico.entity.Livro;
import microservico.repository.LivroRepository;

@Component
public class DataLoader implements CommandLineRunner {

    private final LivroRepository repository;

    public DataLoader(LivroRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) throws Exception {

        BufferedReader br =
                new BufferedReader(
                        new InputStreamReader(
                                getClass().getResourceAsStream(
                                        "/data/livros.csv")));

        br.readLine();

        String linha;

        while ((linha = br.readLine()) != null) {

            String[] dados = linha.split(";");

            Livro livro = new Livro();

            livro.setTitulo(dados[0]);
            livro.setAutor(dados[1]);
            livro.setIsbn(dados[2]);
            livro.setPaginas(
                    Integer.parseInt(dados[3]));
            livro.setAno(
                    Integer.parseInt(dados[4]));

            repository.save(livro);
        }

        br.close();
    }
}