const API_URL = "http://localhost:8080/alunos";

    async function carregarAlunos() {
      const resposta = await fetch(API_URL);
      if (!resposta.ok) {
        console.error("Erro ao carregar alunos");
        return;
      }

      const alunos = await resposta.json();
      const tabela = document.querySelector("#tabelaAlunos tbody");
      tabela.innerHTML = "";

      alunos.forEach(aluno => {
        const linha = `
          <tr>
            <td>${aluno.id || "-"}</td>
            <td>${aluno.nome || "-"}</td>
            <td>${aluno.idade || "-"}</td>
            <td>${aluno.curso || "-"}</td>
            <td>${aluno.endereco || "-"}</td>
          </tr>
        `;
        tabela.innerHTML += linha;
      });
    }

    document.getElementById("formAluno").addEventListener("submit", async (e) => {
      e.preventDefault();
      const nome = document.getElementById("nome").value;
      const idade = document.getElementById("idade").value;
      const curso = document.getElementById("curso").value;
      const endereco = document.getElementById("endereco").value;

      const aluno = { nome, idade, curso, endereco };

      const resposta = await fetch(API_URL, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(aluno),
      });

      const msg = document.getElementById("mensagem");

      if (resposta.ok) {
        msg.textContent = "Aluno cadastrado com sucesso!";
        e.target.reset();
        carregarAlunos();
      } else {
        msg.textContent = "Erro ao cadastrar aluno.";
      }

      setTimeout(() => msg.textContent = "", 3000);
    });

    carregarAlunos();