# XadrezMat 0.5.0 — Etapa 5: Painel pedagógico

## Funcionalidades
- Painel de resultados de Matemática por estudante, turma e ano.
- Totais de estudantes, tentativas, acertos, pontos e aproveitamento.
- Progresso individual e questões com mais erros.
- Exportação CSV via seletor de documentos Android, sem permissão de armazenamento.
- Dados locais Room, sem internet. Preserva esquema do banco versão 3.

## Instalação
Abra a pasta `XadrezMat` no Android Studio, use JDK 17 e SDK 35, sincronize o Gradle e execute o módulo app. Faça login com a conta local, cadastre estudantes, realize atividades em Matemática e abra Relatórios. O CSV contém dados pessoais: compartilhe apenas com pessoas autorizadas.

## Limitações
- Não há sincronização entre dispositivos, nem relatórios de partidas de xadrez.
- O painel não permite editar ou excluir tentativas.
- Indicadores são descritivos e dependem de tentativas previamente realizadas.
- A compilação Android completa ainda precisa ser validada em ambiente com Android SDK e Gradle.
