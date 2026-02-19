// Sistema de Notas - Escola Lírios
// Gerenciamento de dados com localStorage

class SistemaNotas {
    constructor() {
        this.alunos = this.carregarAlunos();
        this.professores = this.carregarProfessores();
        this.inicializar();
    }

    // ===== ALUNOS =====
    cadastrarAluno(matricula, nome) {
        if (this.buscarAluno(matricula)) {
            return { sucesso: false, mensagem: '✗ Aluno com essa matrícula já existe!' };
        }

        const aluno = {
            matricula,
            nome,
            notas: []
        };

        this.alunos.push(aluno);
        this.salvarAlunos();
        return { sucesso: true, mensagem: `✓ Aluno ${nome} cadastrado com sucesso!` };
    }

    buscarAluno(matricula) {
        return this.alunos.find(a => a.matricula === matricula);
    }

    listarAlunos() {
        return this.alunos;
    }

    deletarAluno(matricula) {
        const index = this.alunos.findIndex(a => a.matricula === matricula);
        if (index !== -1) {
            this.alunos.splice(index, 1);
            this.salvarAlunos();
            return true;
        }
        return false;
    }

    // ===== PROFESSORES =====
    cadastrarProfessor(id, nome, disciplina) {
        if (this.buscarProfessor(id)) {
            return { sucesso: false, mensagem: '✗ Professor com esse ID já existe!' };
        }

        const professor = { id, nome, disciplina };
        this.professores.push(professor);
        this.salvarProfessores();
        return { sucesso: true, mensagem: `✓ Professor ${nome} cadastrado com sucesso!` };
    }

    buscarProfessor(id) {
        return this.professores.find(p => p.id === id);
    }

    listarProfessores() {
        return this.professores;
    }

    deletarProfessor(id) {
        const index = this.professores.findIndex(p => p.id === id);
        if (index !== -1) {
            this.professores.splice(index, 1);
            this.salvarProfessores();
            return true;
        }
        return false;
    }

    // ===== NOTAS =====
    adicionarNota(matricula, disciplina, valor) {
        const aluno = this.buscarAluno(matricula);
        if (!aluno) {
            return { sucesso: false, mensagem: '✗ Aluno não encontrado!' };
        }

        if (valor < 0 || valor > 10) {
            return { sucesso: false, mensagem: '✗ Nota deve estar entre 0 e 10!' };
        }

        const nota = {
            disciplina,
            valor,
            data: new Date().toLocaleDateString('pt-BR')
        };

        aluno.notas.push(nota);
        this.salvarAlunos();
        return { sucesso: true, mensagem: `✓ Nota adicionada com sucesso!` };
    }

    obterNotas(matricula) {
        const aluno = this.buscarAluno(matricula);
        return aluno ? aluno.notas : [];
    }

    // ===== CÁLCULOS =====
    calcularMedia(matricula) {
        const aluno = this.buscarAluno(matricula);
        if (!aluno || aluno.notas.length === 0) {
            return 0;
        }

        const soma = aluno.notas.reduce((acc, nota) => acc + nota.valor, 0);
        return (soma / aluno.notas.length).toFixed(2);
    }

    obterSituacao(matricula) {
        const media = parseFloat(this.calcularMedia(matricula));
        return media >= 7.0 ? 'APROVADO' : 'REPROVADO';
    }

    // ===== RELATÓRIOS =====
    obterAprovados() {
        return this.alunos.filter(a => this.obterSituacao(a.matricula) === 'APROVADO');
    }

    obterReprovados() {
        return this.alunos.filter(a => this.obterSituacao(a.matricula) === 'REPROVADO');
    }

    // ===== LOCALSTORAGE =====
    salvarAlunos() {
        localStorage.setItem('alunos', JSON.stringify(this.alunos));
    }

    carregarAlunos() {
        const data = localStorage.getItem('alunos');
        return data ? JSON.parse(data) : [];
    }

    salvarProfessores() {
        localStorage.setItem('professores', JSON.stringify(this.professores));
    }

    carregarProfessores() {
        const data = localStorage.getItem('professores');
        return data ? JSON.parse(data) : [];
    }

    // ===== ESTATÍSTICAS =====
    obterEstatisticas() {
        return {
            totalAlunos: this.alunos.length,
            totalAprovados: this.obterAprovados().length,
            totalReprovados: this.obterReprovados().length,
            totalProfessores: this.professores.length
        };
    }

    inicializar() {
        console.log('✓ Sistema de Notas inicializado');
    }
}

// ===== APLICAÇÃO =====
class App {
    constructor() {
        this.sistema = new SistemaNotas();
        this.elementos = {};
        this.cache = {
            form_aluno: null,
            form_professor: null,
            form_nota: null
        };
        this.setupEventListeners();
        this.atualizarUI();
    }

    // Setup inicial
    setupEventListeners() {
        // Navegação
        document.querySelectorAll('.nav-btn').forEach(btn => {
            btn.addEventListener('click', (e) => this.alterarSecao(e.target.dataset.section));
        });

        // Formulários
        document.getElementById('formAluno').addEventListener('submit', (e) => this.handleCadastrarAluno(e));
        document.getElementById('formProfessor').addEventListener('submit', (e) => this.handleCadastrarProfessor(e));
        document.getElementById('formNota').addEventListener('submit', (e) => this.handleAdicionarNota(e));
        document.getElementById('formBuscaNotas').addEventListener('submit', (e) => this.handleBuscaNotas(e));
        document.getElementById('formConsultaMedia').addEventListener('submit', (e) => this.handleConsultaMedia(e));
    }

    // Navegação
    alterarSecao(secao) {
        // Remover classe active de todos os botões e seções
        document.querySelectorAll('.nav-btn').forEach(btn => btn.classList.remove('active'));
        document.querySelectorAll('.section').forEach(sec => sec.classList.remove('active'));

        // Adicionar classe active ao selecionado
        document.querySelector(`[data-section="${secao}"]`).classList.add('active');
        document.getElementById(secao).classList.add('active');

        // Atualizar conteúdo
        if (secao === 'alunos') this.atualizarListaAlunos();
        if (secao === 'professores') this.atualizarListaProfessores();
        if (secao === 'dashboard') this.atualizarDashboard();
    }

    // ===== ALUNOS =====
    handleCadastrarAluno(e) {
        e.preventDefault();

        const matricula = document.getElementById('matricula').value.trim();
        const nome = document.getElementById('nomeAluno').value.trim();

        if (!matricula || !nome) {
            this.mostrarToast('Preencha todos os campos!', 'error');
            return;
        }

        const resultado = this.sistema.cadastrarAluno(matricula, nome);
        this.mostrarToast(resultado.mensagem, resultado.sucesso ? 'success' : 'error');

        if (resultado.sucesso) {
            e.target.reset();
            this.atualizarListaAlunos();
            this.atualizarDashboard();
            this.atualizarSelectAlunos();
        }
    }

    atualizarListaAlunos() {
        const alunos = this.sistema.listarAlunos();
        const lista = document.getElementById('listaAlunos');

        if (alunos.length === 0) {
            lista.innerHTML = '<p class="empty-message">Nenhum aluno cadastrado</p>';
            return;
        }

        lista.innerHTML = alunos.map(aluno => `
            <div class="card list-item">
                <div class="list-item-info">
                    <h4>${aluno.nome}</h4>
                    <p>Matrícula: ${aluno.matricula}</p>
                    <p>Média: <strong>${this.sistema.calcularMedia(aluno.matricula)}</strong></p>
                </div>
                <div>
                    <span class="status-badge ${this.sistema.obterSituacao(aluno.matricula).toLowerCase()}">
                        ${this.sistema.obterSituacao(aluno.matricula)}
                    </span>
                    <button class="btn btn-danger btn-small" onclick="app.deletarAluno('${aluno.matricula}')">Deletar</button>
                </div>
            </div>
        `).join('');
    }

    deletarAluno(matricula) {
        if (confirm(`Tem certeza que deseja deletar este aluno?`)) {
            this.sistema.deletarAluno(matricula);
            this.atualizarListaAlunos();
            this.atualizarDashboard();
            this.atualizarSelectAlunos();
            this.mostrarToast('✓ Aluno deletado com sucesso!', 'success');
        }
    }

    atualizarSelectAlunos() {
        const select = document.getElementById('matriculaAluno');
        const alunos = this.sistema.listarAlunos();
        const valor = select.value;

        select.innerHTML = '<option value="">Selecione um aluno</option>';
        alunos.forEach(aluno => {
            const option = document.createElement('option');
            option.value = aluno.matricula;
            option.textContent = `${aluno.nome} (${aluno.matricula})`;
            select.appendChild(option);
        });

        select.value = valor;
    }

    // ===== PROFESSORES =====
    handleCadastrarProfessor(e) {
        e.preventDefault();

        const id = document.getElementById('idProfessor').value.trim();
        const nome = document.getElementById('nomeProfessor').value.trim();
        const disciplina = document.getElementById('disciplina').value.trim();

        if (!id || !nome || !disciplina) {
            this.mostrarToast('Preencha todos os campos!', 'error');
            return;
        }

        const resultado = this.sistema.cadastrarProfessor(id, nome, disciplina);
        this.mostrarToast(resultado.mensagem, resultado.sucesso ? 'success' : 'error');

        if (resultado.sucesso) {
            e.target.reset();
            this.atualizarListaProfessores();
            this.atualizarDashboard();
        }
    }

    atualizarListaProfessores() {
        const professores = this.sistema.listarProfessores();
        const lista = document.getElementById('listaProfessores');

        if (professores.length === 0) {
            lista.innerHTML = '<p class="empty-message">Nenhum professor cadastrado</p>';
            return;
        }

        lista.innerHTML = professores.map(prof => `
            <div class="card list-item">
                <div class="list-item-info">
                    <h4>${prof.nome}</h4>
                    <p>ID: ${prof.id}</p>
                    <p>Disciplina: ${prof.disciplina}</p>
                </div>
                <button class="btn btn-danger btn-small" onclick="app.deletarProfessor('${prof.id}')">Deletar</button>
            </div>
        `).join('');
    }

    deletarProfessor(id) {
        if (confirm('Tem certeza que deseja deletar este professor?')) {
            this.sistema.deletarProfessor(id);
            this.atualizarListaProfessores();
            this.atualizarDashboard();
            this.mostrarToast('✓ Professor deletado com sucesso!', 'success');
        }
    }

    // ===== NOTAS =====
    handleAdicionarNota(e) {
        e.preventDefault();

        const matricula = document.getElementById('matriculaAluno').value.trim();
        const disciplina = document.getElementById('disciplinaNota').value.trim();
        const valor = parseFloat(document.getElementById('valorNota').value);

        if (!matricula || !disciplina || isNaN(valor)) {
            this.mostrarToast('Preencha todos os campos!', 'error');
            return;
        }

        const resultado = this.sistema.adicionarNota(matricula, disciplina, valor);
        this.mostrarToast(resultado.mensagem, resultado.sucesso ? 'success' : 'error');

        if (resultado.sucesso) {
            e.target.reset();
            this.atualizarListaAlunos();
            this.atualizarDashboard();
        }
    }

    handleBuscaNotas(e) {
        e.preventDefault();

        const matricula = document.getElementById('matriculaConsulta').value.trim();
        const container = document.getElementById('notasAluno');

        const aluno = this.sistema.buscarAluno(matricula);
        if (!aluno) {
            container.innerHTML = '<p class="empty-message">✗ Aluno não encontrado</p>';
            return;
        }

        const notas = this.sistema.obterNotas(matricula);
        if (notas.length === 0) {
            container.innerHTML = '<p class="empty-message">Nenhuma nota registrada</p>';
            return;
        }

        const media = this.sistema.calcularMedia(matricula);
        const situacao = this.sistema.obterSituacao(matricula);

        let html = `
            <h4>${aluno.nome}</h4>
            <p><strong>Matrícula:</strong> ${aluno.matricula}</p>
            <p><strong>Média:</strong> ${media} | <strong>Situação:</strong> 
                <span class="status-badge ${situacao.toLowerCase()}">${situacao}</span>
            </p>
            <h5>Notas:</h5>
        `;

        notas.forEach(nota => {
            html += `
                <div class="nota-badge">
                    <strong>${nota.disciplina}</strong>: ${nota.valor} (${nota.data})
                </div>
            `;
        });

        container.innerHTML = html;
    }

    // ===== RELATÓRIOS =====
    mostrarAprovados() {
        const aprovados = this.sistema.obterAprovados();
        const container = document.getElementById('aprovados');

        if (aprovados.length === 0) {
            container.innerHTML = '<p class="empty-message">Nenhum aluno aprovado</p>';
            return;
        }

        container.innerHTML = aprovados.map(aluno => `
            <div class="nota-badge">
                <strong>${aluno.nome}</strong><br>
                Média: ${this.sistema.calcularMedia(aluno.matricula)}
            </div>
        `).join('');
    }

    mostrarReprovados() {
        const reprovados = this.sistema.obterReprovados();
        const container = document.getElementById('reprovados');

        if (reprovados.length === 0) {
            container.innerHTML = '<p class="empty-message">Nenhum aluno reprovado</p>';
            return;
        }

        container.innerHTML = reprovados.map(aluno => `
            <div class="nota-badge">
                <strong>${aluno.nome}</strong><br>
                Média: ${this.sistema.calcularMedia(aluno.matricula)}
            </div>
        `).join('');
    }

    handleConsultaMedia(e) {
        e.preventDefault();

        const matricula = document.getElementById('matriculaMedia').value.trim();
        const container = document.getElementById('mediaAluno');

        const aluno = this.sistema.buscarAluno(matricula);
        if (!aluno) {
            container.innerHTML = '<p class="empty-message">✗ Aluno não encontrado</p>';
            return;
        }

        const media = this.sistema.calcularMedia(matricula);
        const situacao = this.sistema.obterSituacao(matricula);

        container.innerHTML = `
            <h4>${aluno.nome}</h4>
            <p><strong>Média:</strong> ${media}</p>
            <p><strong>Situação:</strong> 
                <span class="status-badge ${situacao.toLowerCase()}">${situacao}</span>
            </p>
        `;
    }

    // ===== DASHBOARD =====
    atualizarDashboard() {
        const stats = this.sistema.obterEstatisticas();
        document.getElementById('totalAlunos').textContent = stats.totalAlunos;
        document.getElementById('totalAprovados').textContent = stats.totalAprovados;
        document.getElementById('totalReprovados').textContent = stats.totalReprovados;
        document.getElementById('totalProfessores').textContent = stats.totalProfessores;
    }

    // ===== TOAST =====
    mostrarToast(mensagem, tipo = 'success') {
        const toast = document.getElementById('toast');
        toast.textContent = mensagem;
        toast.className = `toast show ${tipo}`;
        
        setTimeout(() => {
            toast.classList.remove('show');
        }, 3000);
    }

    // ===== ATUALIZAR UI =====
    atualizarUI() {
        this.atualizarDashboard();
        this.atualizarSelectAlunos();
        this.atualizarListaAlunos();
        this.atualizarListaProfessores();
    }
}

// Inicializar aplicação
let app;
document.addEventListener('DOMContentLoaded', () => {
    app = new App();
});
