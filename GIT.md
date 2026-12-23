**Principais comandos git**  
*Criando o repositório*

    - git init (cria repositório na pasta atual)
    - git clone <url> (baixa um respositório existente)
    - git remote add origin <url>  (conecta o repositorio local ao github)  
*Dia a dia* 

    - git status (mostra o que mudou)
    - git diff (mostra as alterações ainda não adicionadas)
    - git add . (prepara as alterações para o commit)
    - git add index.html          # só um arquivo
    - git add src/                # só uma pasta
    - git commit -m "mensagem" (salva uma versão)
    - git push (envia os commits)
    - git push -u origin main (primeiro envio da branch main)
    - git pull (traz as novidades do repositorio remoto)
    - git branch (lista as branches)
    - git switch -c nova-feature (cria uma branch e muda para ela)
    - git switch main (volta para a main)
    - git merge nova-feature (junta uma outra branch na atual)
    - git branch -d nova-feature (apaga uma branch já mesclada)



