# 🎓 Sistema de Notas - Escola Lírios

Sistema completo de gestão de notas desenvolvido com **Java (POO)** no backend e **HTML/CSS/JavaScript** no frontend.

## ✨ Funcionalidades

✅ **Cadastro de Alunos** - Registre novos alunos com matrícula e nome
✅ **Inserir Notas** - Adicione notas por disciplina para cada aluno
✅ **Cálculo Automático de Média** - Média aritmética das notas
✅ **Situação Automática** - Aprovado (≥7.0) ou Reprovado (<7.0)
✅ **Listar Alunos** - Visualize todos os cadastrados
✅ **Menu Interativo** - Interface intuitiva com Scanner em Java
✅ **Gerenciar Professores** - Cadastre professores e disciplinas
✅ **Relatórios** - Consulte aprovados, reprovados e médias
✅ **Interface Web** - Frontend moderno e responsivo

---

## 📁 Estrutura do Projeto

```
calculadora/
├── src/main/java/com/escola_lirios/
│   ├── Aluno.java              # Classe de alunos com notas
│   ├── Nota.java               # Classe de notas
│   ├── Professor.java          # Classe de professores
│   ├── Escola.java             # Classe principal da escola
│   └── SistemaNotas.java       # Menu interativo com Scanner
└── frontend/
    ├── index.html              # Interface web
    ├── style.css               # Estilos
    └── script.js               # Lógica JavaScriptpom.xml
```

---

## 🚀 Como Usar

### **Opção 1: Backend Java (Menu Com Scanner)**

#### Compilar
```bash
cd src/main/java
javac com/escola_lirios/*.java
```

#### Executar
```bash
cd src/main/java
java com.escola_lirios.SistemaNotas
```

#### Menu Interativo
```
╔════════════════════════════════════════╗
║    SISTEMA DE NOTAS - ESCOLA LÍRIOS    ║
╚════════════════════════════════════════╝
1. Gerenciar Alunos
2. Gerenciar Professores
3. Inserir Notas
4. Relatórios e Consultas
5. Sair
```

---

### **Opção 2: Frontend Web (Interface Gráfica)**

1. Abra o arquivo `frontend/index.html` em um navegador
2. Interface intuitiva com as mesmas funcionalidades
3. Dados salvos em localStorage (persiste mesmo fechando)

---

## 📚 Classes Java (POO)

### **Aluno.java**
```java
- Atributos: matricula, nome, notas
- Métodos: 
  - adicionarNota()
  - calcularMedia()
  - obterSituacao()
  - listarNotas()
```

### **Nota.java**
```java
- Atributos: disciplina, valor
- Métodos: getDisciplina(), getValor(), setValor()
```

### **Professor.java**
```java
- Atributos: id, nome, disciplina
- Métodos: getId(), getNome(), getDisciplina()
```

### **Escola.java**
```java
- Atributos: nome, alunos[], professores[]
- Métodos:
  - cadastrarAluno()
  - cadastrarProfessor()
  - buscarAluno()
  - listarAlunos()
  - listarProfessores()
```

### **SistemaNotas.java**
```java
- Menu principal com Scanner
- Submenus para: Alunos, Professores, Notas, Relatórios
- Validações e tratamento de erros
```

---

## 🎨 Frontend - Recursos

- **Dashboard** - Estatísticas em tempo real
- **Seções Navegáveis** - 5 abas principais
- **Formulários** - Cadastro e consultas
- **Relatórios** - Alunos aprovados/reprovados
- **Responsivo** - Funciona em celular, tablet e desktop
- **LocalStorage** - Dados persistem entre sessões

---

## 📋 Exemplo de Uso

### Java (Menu Scanner):
```
Escolha uma opção: 1
--- GERENCIAR ALUNOS ---
1. Cadastrar Aluno
2. Listar Alunos
3. Ver Notas de um Aluno
4. Voltar

Escolha uma opção: 1
Matrícula: 001
Nome do Aluno: João Silva
✓ Aluno João Silva cadastrado com sucesso!
```

### Frontend:
1. Clique em "Alunos"
2. Preencha: Matrícula e Nome
3. Clique em "Cadastrar"
4. Vá para "Notas" e adicione notas
5. Verifique a média no Dashboard ou em "Relatórios"

---

## 🎯 Requisitos Atendidos

✅ Linguagem POO e Java
✅ HTML, CSS, JavaScript
✅ Cadastrar aluno
✅ Inserir notas
✅ Calcular média automaticamente
✅ Mostrar situação (Aprovado/Reprovado)
✅ Listar alunos
✅ Menu interativo (Scanner)
✅ Escola: Lírios

---

## 📝 Critério de Aprovação

- **Média ≥ 7.0** = ✅ APROVADO
- **Média < 7.0** = ❌ REPROVADO

---

## 🛠️ Tecnologias

- **Backend**: Java 8+, POO, Collections, Scanner
- **Frontend**: HTML5, CSS3, JavaScript (ES6+), localStorage
- **Design**: Responsivo, Gradientes, Cards, Animações

---

## 📌 Notas

- Os dados do frontend são salvos em localStorage do navegador
- O backend Java é independente e usa estruturas em memória
- Ambos implementam as mesmas funcionalidades
- Use o frontend para uma experiência mais visual
- Use o Java para um sistema mais robusto com Scanner

---

**Desenvolvido com ❤️ para Escola Lírios**
