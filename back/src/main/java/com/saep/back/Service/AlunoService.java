package com.saep.back.Service;

import com.saep.back.DTO.AlunoLoginDTO;
import com.saep.back.Entity.Aluno;
import com.saep.back.Repository.AlunoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AlunoService {

    @Autowired
    private AlunoRepository alunoRepository;

    public Aluno salvarAluno(Aluno aluno){
        return alunoRepository.save(aluno);
    }

    public List<Aluno> obterListaAlunos(){
        List<Aluno> alunos = alunoRepository.findAll();
        return alunos;
    }

    public Optional<Aluno> obterAlunoPorId(Integer id){
        return alunoRepository.findById(id);
    }

    public ResponseEntity<Boolean> atualizarAluno (Aluno aluno, Integer id){
        if(!alunoRepository.existsById(id)){
            return ResponseEntity.notFound().build();
        }
        aluno.setId(id);
        alunoRepository.save(aluno);
        return new ResponseEntity<Boolean>(true, HttpStatus.OK);
    }

    public ResponseEntity<Object> deletarAluno (Integer id){
        if(!alunoRepository.existsById(id)){
            return ResponseEntity.notFound().build();
        }
        alunoRepository.deleteById(id);
        return null;

    }

    public boolean loginAluno(AlunoLoginDTO alunoLoginDTO) {
        return alunoRepository.findByEmail(alunoLoginDTO.getEmail())
                .map(paciente -> paciente.getSenha().equals(alunoLoginDTO.getSenha()))
                .orElse(false);
    }
}
