# Sistema de Controle de Ponto

Programa em Java, via console, para cadastrar funcionários e registrar seus horários de entrada e saída (ponto), respeitando as regras de negócio de cada tipo de funcionário.

## Funcionalidades

- Cadastrar funcionários de 5 tipos diferentes: **gerente, coordenador, analista, assistente e estagiário**.
- Registrar ponto (entrada e saída) para um funcionário em uma data específica.
- Buscar um funcionário pelo ID.
- Remover um funcionário pelo ID.
- Listar todos os registros de ponto de um funcionário.
- Menu interativo que se repete até o usuário optar por sair.

## Regras de negócio

- **Gerentes e estagiários não batem ponto.** Uma tentativa de registrar ponto para eles é bloqueada.
- **Limite de horas extras por dia:**
    - Analistas e assistentes: até **3 horas** extras.
    - Coordenadores: até **5 horas** extras.
    - Um registro que ultrapasse o limite do tipo é recusado.
- **Um registro de ponto é inválido, e portanto recusado, se:**
    - o horário de saída for anterior ou igual ao de entrada;
    - o horário de entrada for antes das **06:00**;
    - o horário de saída for depois das **22:00**.
- **Cálculo das horas trabalhadas:** é descontada, por padrão, **1 hora de almoço** do intervalo entre entrada e saída.
- **Cálculo das horas extras:** considera-se uma jornada padrão de **8 horas/dia**; tudo que passar disso (após o desconto do almoço) conta como hora extra.

## Estrutura do projeto

```
sistema-rh/
├── src/
│   ├── TipoFuncionario.java   # enum com os 5 tipos e suas regras (bate ponto? limite de horas extras?)
│   ├── RegistroPonto.java     # representa um registro de ponto (data, entrada, saída, horas calculadas)
│   ├── Funcionario.java       # dados do funcionário + sua lista de registros de ponto
│   ├── SistemaRH.java         # lógica de negócio: cadastro, busca, remoção e validações de registro
│   └── Main.java              # menu no console e leitura de input do usuário
└── README.md
```

## Como compilar e executar

Pré-requisito: **JDK 17 ou superior** instalado (o projeto usa `java.time` e não depende de bibliotecas externas).

Dentro da pasta `src`:

```bash
# Compilar todos os arquivos
javac *.java

# Executar
java Main
```

## Exemplo de uso

```
========================================
 Bem-vindo(a) ao Sistema de Controle de Ponto
========================================

----- MENU -----
1 - Cadastrar funcionário
2 - Registrar horário (entrada/saída)
3 - Buscar funcionário por ID
4 - Remover funcionário por ID
5 - Listar registros de horas de um funcionário
6 - Sair
Escolha uma opção: 1
Nome do funcionário: Ana
ID do funcionário: 1
Tipos disponíveis:
1 - GERENTE
2 - COORDENADOR
3 - ANALISTA
4 - ASSISTENTE
5 - ESTAGIARIO
Escolha o tipo: 3
Funcionário cadastrado com sucesso.
```

Registrando um ponto válido:

```
Escolha uma opção: 2
ID do funcionário: 1
Data (formato AAAA-MM-DD): 2025-05-20
Horário de entrada (formato HH:MM): 08:00
Horário de saída (formato HH:MM): 18:00
Registro realizado com sucesso.
```

Tentando registrar ponto para um gerente:

```
Escolha uma opção: 2
ID do funcionário: 2
...
Funcionários do tipo GERENTE não batem ponto.
```

## Decisões de design

- **`TipoFuncionario` é um enum**, não uma `String`: cada tipo já carrega consigo se pode bater ponto e qual o limite de horas extras, evitando `if/else` espalhados pelo código para checar o tipo.
- **`id` do funcionário é imutável** (`final`): como ele é usado como chave de busca e remoção, não faz sentido permitir alterá-lo depois do cadastro.
- **`nome` é editável**: pode ser corrigido após o cadastro, caso tenha sido digitado errado.
- Os funcionários são armazenados em um `Map<Integer, Funcionario>`, o que torna busca e remoção por ID diretas.