Interação com ChatGPT
---------------------
Prompt: 
- Tenho ficheiros muito grandes com filmes, generos, etcetera
- sem me dares codigo, dá me 2 sugestões de implementação de uma função eficiente para comparar um inteiro, o budget, com os budgets que estão associados aos filmes, de maneira a retornar os budgets e respetivos filmes que ultrapassam o valor dado

Resposta:
1 - Indexação por Orçamento (Pré-processamento com Mapa Ordenado)
- Quando usar: Quando vais fazer muitas queries do tipo "filmes com budget > X" e queres desempenho rápido.

- Estratégia:
No carregamento inicial dos dados, crias uma estrutura como um TreeMap<Integer, List<Filme>> (ou NavigableMap).

Cada chave é um budget, e os valores são listas de filmes com esse budget.

Quando precisas dos filmes com orçamento superior a X, usas:
map.tailMap(X + 1) // retorna só os budgets superiors

Depois só percorres os valores.

- Vantagens:
Muito rápido a consultar (log(n) para a query).
Ideal se vais fazer múltiplas chamadas ou buscas com diferentes valores.

- Custo:
Usa mais memória (manténs todos os dados em RAM).
Pré-processamento inicial ligeiramente mais pesado.


2 - Streaming com Filtro Direto (Leitura Linha a Linha)
- Quando usar: Quando queres baixo uso de memória ou só vais fazer 1 ou poucas buscas.

- Estratégia:
Abres o ficheiro e lês linha a linha.

Para cada linha:
Parsas o budget
Se budget > X, guardas o filme no resultado

Assim evitas carregar o ficheiro inteiro em memória.

- Vantagens:
Muito leve em memória
Simples de implementar

- Custo:
Mais lento se tiveres de repetir várias buscas (porque reprocessa tudo)
Sem ordenação automática, a menos que ordenes o resultado final


- Análise crítica:
Optámos pela solução 2 pelas seguintes razões:
- Mais leve em memória
- Mais vantajoso para as necessidades e o propósito do commando

COMANDO CRIATIVO
Nome: TOP_10_MOVIES_WITH_BUDGET_ABOVE <minBudget>
Descrição: Retorna os 10 filmes com maior orçamento acima de <minBudget>.
Exemplo:
TOP_10_MOVIES_WITH_BUDGET_ABOVE 100000000
Vingadores:356000000
Titanic:200000000
