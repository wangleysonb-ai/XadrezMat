# XadrezMat 0.6.0 — Etapa 6 (validação parcial e troca offline)

## Entregue
- Exportação/importação manual de tentativas de Matemática via JSON usando o seletor de documentos Android (SAF).
- Importação transacional, validação de formato, limites de tamanho e idempotência por ID da tentativa.
- Nenhum nome, senha ou cadastro de estudante é exportado; o ID pseudônimo de estudante permanece no arquivo.
- Mantém etapas 1–5 e dados locais Room.

## Limites importantes
- **Não é sincronização automática em nuvem.** Firebase, autenticação remota, criptografia de backups, políticas de conflito para cadastros e sincronização multidispositivo ainda não foram implementados.
- Para consolidar resultados em diferentes aparelhos, os IDs de estudantes devem coincidir. Importar tentativas sem cadastros correspondentes não criará estudantes automaticamente.
- Não use dados reais de menores sem avaliação de segurança/LGPD e consentimentos ou bases legais aplicáveis.
- Sem compilação Android validada neste ambiente; execute no Android Studio antes de uso.

## Teste manual
1. Entre como administrador/professor, crie estudante e responda questões.
2. No painel, abra Transferência offline e exporte o JSON.
3. Importe o mesmo JSON duas vezes: na segunda vez, 0 novos registros devem ser adicionados.
4. Reinicie o aplicativo e verifique os relatórios.
5. Teste JSON inválido e arquivos grandes.
