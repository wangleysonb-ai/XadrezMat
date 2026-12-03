# XadrezMat — Etapa 4 (0.4.0)

Continuação das etapas 1–3. Kotlin, Jetpack Compose, Hilt e Room.

## Novo nesta versão
- Matemática por ano (1º ao 9º): 27 questões introdutórias contextualizadas no xadrez.
- Seleção de estudante previamente cadastrado.
- Correção automática de respostas inteiras, feedback explicativo, 10 pontos por acerto.
- Conquistas progressivas (Iniciante, Explorador, Estrategista, Mestre dos Números).
- Histórico de tentativas offline em Room (nova tabela math_attempts).
- Migração Room 2→3 sem excluir os dados das etapas anteriores.
- Acesso pela opção Matemática do painel escolar.

## Executar
Abra a pasta XadrezMat no Android Studio, sincronize Gradle com JDK 17 e SDK 35, execute `app`.
Cadastre um administrador e um estudante na Gestão Escolar. Abra Matemática e selecione o estudante.

## Limites
A biblioteca de questões é demonstrativa e precisa de revisão e ampliação curricular. O acesso à tela Matemática usa o fluxo de navegação existente; antes de implantação real, devem ser fortalecidas as autorizações por perfil e proteção de dados. Não há sincronização Firebase, relatórios avançados nem IA. Não foi possível compilar o APK neste ambiente. Testar em Android Studio antes de utilizar dados reais.
