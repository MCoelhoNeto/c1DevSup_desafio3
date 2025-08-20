
Java Spring Professional 

DESAFIO: - API REST, camadas, CRUD, exceções, validações

# Aluno : Marcio Coelho Pereira do Carmo Neto 




"Você deverá entregar um projeto Spring Boot contendo um CRUD completo de web services REST para
acessar um recurso de clientes, contendo as cinco operações básicas aprendidas no capítulo:
#### Busca paginada de recursos 
#### Busca de recurso por id
#### Inserir novo recurso
#### Atualizar recurso
#### Deletar recurso

![entidade](./imgs/entidadeClient.png)

"Seu projeto deverá tratar as seguintes exceções:
 Id não encontrado (para GET por id, PUT e DELETE), retornando código 404.
 Erro de validação, retornando código 422 e mensagens customizada para cada campo inválido. As
regras de validação são:
o Nome: não pode ser vazio
o Data de nascimento: não pode ser data futura"

### Critérios de correção:
Critérios de correção:
Mínimo para aprovação: 8 de 10
- Busca por id retorna cliente existente

- Busca por id retorna 404 para cliente inexistente

- Busca paginada retorna listagem paginada corretamente

- Inserção de cliente insere cliente com dados válidos

- Inserção de cliente retorna 422 e mensagens customizadas com dados inválidos

- Atualização de cliente atualiza cliente com dados válidos

- Atualização de cliente retorna 404 para cliente inexistente

- Atualização de cliente retorna 422 e mensagens customizadas com dados inválidos

- Deleção de cliente deleta cliente existente

- Deleção de cliente retorna 404 para cliente inexistente

### Competências avaliadas:
- Implementação de operações de CRUD

- Tratamento de exceções

- Customização de respostas HTTP

- Validação de dados com Bean Validation


## init 
![Diagrama02](./imgs/spring.io.png)