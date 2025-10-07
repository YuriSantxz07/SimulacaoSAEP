package com.saep.back.Controller;

import com.saep.back.DTO.AlunoLoginDTO;
import com.saep.back.Entity.Aluno;
import com.saep.back.Repository.AlunoRepository;
import com.saep.back.Service.AlunoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/alunos")
public class AlunoController {

    @Autowired
    private AlunoService alunoService;


    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> loginAluno(@RequestBody AlunoLoginDTO loginDTO) {
        Map<String, Object> response = new HashMap<>();
        boolean isAuthenticated = alunoService.loginAluno(loginDTO);

        if (isAuthenticated) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }
    }

    @PostMapping
    public ResponseEntity<Aluno> criarAluno(@RequestBody Aluno aluno){
        Aluno novoAluno = alunoService.salvarAluno(aluno);
        return new ResponseEntity<Aluno>(aluno, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Aluno>> listaAlunos (){
        List<Aluno> alunos = alunoService.obterListaAlunos();
        return new ResponseEntity<>(alunos, HttpStatus.OK);
    }

    @GetMapping("/id")
    public ResponseEntity<Aluno> alunoPorId (@RequestParam Integer id){
        Optional<Aluno> aluno = alunoService.obterAlunoPorId(id);
        return aluno.map(ResponseEntity::ok)
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PutMapping("/id")
    public ResponseEntity<String> updateAluno (@RequestParam Integer id, @RequestBody Aluno aluno){
        alunoService.atualizarAluno(aluno, id);
        return new ResponseEntity<String>("Aluno Atualizado com sucesso!", HttpStatus.OK);

    }
    @DeleteMapping("/id")
    public ResponseEntity<String> deletaAluno(@RequestParam Integer id){
        alunoService.deletarAluno(id);
        return new ResponseEntity<String>("Aluno deletado com sucesso!", HttpStatus.OK);

    }
}
