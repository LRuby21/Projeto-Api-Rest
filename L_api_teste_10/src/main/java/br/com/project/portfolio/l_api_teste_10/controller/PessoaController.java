package br.com.project.portfolio.l_api_teste_10.controller;

import br.com.project.portfolio.l_api_teste_10.modell.Pessoa;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

@Log4j2
@RestController
@RequestMapping("/api")
public class PessoaController {

    private List<Pessoa> pessoas = new ArrayList<>();
    private AtomicInteger sequencial = new AtomicInteger(1);

    @GetMapping("/listar")
    public ResponseEntity<?> obterListaDePessoas() {
        return ResponseEntity.status(HttpStatus.OK).body(pessoas);
    }

    @GetMapping("/Buscar/{id}")
    public ResponseEntity<?> obterPessoa(@PathVariable Integer id) {

        for (Pessoa p : pessoas) {
            if (p.getId().equals(id))
                return ResponseEntity.status(HttpStatus.OK).body(p);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Pessoa não encontrada");
    }

    @PutMapping("/atualizar")
    public ResponseEntity<?> atualizarPessoa(
            @RequestBody Pessoa pessoa
    ) {
        log.info("Setando o objeto encontrado como falso");
        Pessoa pessoaEncontrada = null;

        log.info("Varrendo a lista de pessoas para localizar a pessoa a ser editada");
        for (Pessoa e : pessoas) {
            if (e.getId().equals(pessoa.getId())) {
                pessoaEncontrada = e;
            }
        }
        if (Objects.isNull(pessoaEncontrada))
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Usuario não encontrado");

        log.info("Pessoa encontrada para ser editada");
        log.info("Removendo os dados Antigos da lista(Apenas da Pessoa que sera editada");
        pessoas.remove(pessoaEncontrada);

        log.info("Adicionado os dados alterados");
        pessoas.add(pessoa);

        return ResponseEntity.status(HttpStatus.OK).body(pessoaEncontrada);

    }

    @PostMapping("/cadastrar")
    public ResponseEntity<?> incluirPessoa(
            @RequestBody Pessoa pessoa
    ) {
        for (Pessoa e : pessoas) {
            if (e.getNome().equalsIgnoreCase(pessoa.getNome()))
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Usuário já foi cadastrado");
        }
        pessoa.setId(sequencial.getAndIncrement());
        pessoas.add(pessoa);
        return ResponseEntity.status(HttpStatus.OK).body(pessoa);
    }
@DeleteMapping("/deletar/{id}")
    public ResponseEntity<?> deletarPessoa(@PathVariable("id")Integer id){
        Pessoa pessoaRemovida =  null;

        for (Pessoa p : pessoas){
            if (p.getId().equals(id))
                pessoaRemovida = p;
        }
        pessoas.remove(pessoaRemovida);
        return ResponseEntity.status(HttpStatus.OK).body("A pessoa removida" + pessoaRemovida.getNome() + "Foi removida");
    }

}
