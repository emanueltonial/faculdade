# Feriados BR

App em React Native (Expo Snack) que consome a **BrasilAPI** para listar feriados nacionais e estaduais, usando `FlatList` e `SectionList`.

> [!info] Como rodar
> 1. Abra o [snack.expo.dev](https://snack.expo.dev) e crie um Snack novo
> 2. Substitua `App.js` e `package.json`, e crie a pasta `components/` com os arquivos daqui
> 3. Teste no Web, no Expo Go (QR code) ou no emulador

---

## 1. Requisição GET no navegador

A doc da BrasilAPI mostra `/feriados/v1/{ano}`, mas falta o prefixo `/api`. A rota certa é:

```
https://brasilapi.com.br/api/feriados/v1/2026
```

Resposta (um **array**, não um objeto só como no ViaCEP):

```json
[
  { "date": "2026-01-01", "name": "Confraternização mundial", "type": "national", "weekday": "quinta-feira" },
  { "date": "2026-02-16", "name": "Carnaval", "type": "national", "weekday": "segunda-feira" },
  { "date": "2026-02-17", "name": "Carnaval", "type": "national", "weekday": "terça-feira" }
]
```

| Campo | Tipo | Observação |
| --- | --- | --- |
| `date` | string `AAAA-MM-DD` | dá pra ordenar e comparar como texto |
| `name` | string | **Carnaval aparece 2x** (seg e ter) |
| `type` | `national` ou `state` | `state` só aparece com `?uf=` |
| `weekday` | string | **não vem** nos feriados estaduais |
| `state` | string | só nos estaduais, ex.: `"RS"` |

> [!warning] Casos de erro (vale testar no navegador)
> | Requisição | Resultado |
> | --- | --- |
> | `/api/feriados/v1/` | 400, "Por favor informe um ano." |
> | `/api/feriados/v1/1800` | 404, ano fora do intervalo **1900 a 2199** |
> | `/api/feriados/v1/2026?uf=XX` | 400, "UF inválida" |

---

## 2. Requisição via código (fetch)

```js
fetch('https://brasilapi.com.br/api/feriados/v1/2026')
  .then((resposta) => resposta.json())
  .then((feriados) => {
    console.log(feriados.length);
    console.table(feriados);
  })
  .catch((erro) => console.log('Falhou:', erro));
```

> [!warning] Erro da API não cai no catch
> Com ano inválido a API responde 400/404 com um **objeto** `{ message }` em vez do array. O `fetch` só cai no `catch` em erro de rede, por isso o app testa `if (dados.message)`.

---

## 3. Desvinculando e processando cada item

```js
fetch('https://brasilapi.com.br/api/feriados/v1/2026')
  .then((resposta) => resposta.json())
  .then((feriados) => {
    feriados.forEach((feriado) => console.log(feriado.date + ': ' + feriado.name));

    const nomes = feriados.map((feriado) => feriado.name);
    const junho = feriados.filter((feriado) => feriado.date.split('-')[1] == '06');
    const natal = feriados.find((feriado) => feriado.name == 'Natal');

    console.log(nomes, junho, natal);
  });
```

> [!danger] Pegadinha de fuso horário
> `new Date('2026-01-01')` é lido como UTC e no Brasil vira 31/12 às 21h, errando o dia da semana.
> No app a data é montada com meio-dia: `new Date(data + 'T12:00:00')`.

---

## 4. Variações da API: query parameter `uf`

A doc não deixa claro, mas no código-fonte da BrasilAPI o parâmetro se chama **`uf`**:

```
https://brasilapi.com.br/api/feriados/v1/2026?uf=RS
```

Devolve **nacionais + estaduais daquele estado**, já ordenados. Só aceita um estado por vez, então para listar os estaduais do país inteiro o app faz uma requisição por estado com `Promise.all`.

> [!note] Limitação da API
> A BrasilAPI guarda **só um feriado estadual por UF** (ex.: RS = Revolução Farroupilha, 20/09).

---

## 5. O app

| Tela | Requisito da atividade | Lista |
| --- | --- | --- |
| Feriados do ano | ano, estado opcional (`?uf=`) e filtro de meses | `FlatList` |
| Feriados estaduais | só estaduais do país todo, uma seção por estado, com filtro por UF | `SectionList` |
| Feriados móveis | em que dia cai Carnaval, Sexta-feira Santa, Páscoa ou Corpus Christi em vários anos | `FlatList` |
| Chutador | digita um dia e diz se é feriado e de que tipo | `FlatList` |
| Feriadômetro | seg/sex (3 dias), ter/qui (emenda) e desperdiçados no domingo | `SectionList` |
| Ranking de anos | compara um intervalo de anos e ordena pelo número de feriadões, mostrando o melhor e o pior ano para folgar | `FlatList` |

### Estrutura

```
App.js                  menu com useState
components/
  Botao.js              botão padrão
  Campo.js              label + TextInput
  Checkbox.js           checkbox
  Tela.js               layout com título e botão Voltar
  ItemFeriado.js        card do feriado
  Cabecalho.js          título de seção da SectionList
  Nacionais.js
  Estaduais.js
  Moveis.js
  Chutador.js
  Feriadometro.js
  Ranking.js
  ItemRanking.js        card do ranking com a posição
```

### FlatList vs SectionList

| | `FlatList` | `SectionList` |
| --- | --- | --- |
| Dados | `[item, item]` | `[{ title, data: [item] }]` |
| Render | `renderItem` | `renderItem` + `renderSectionHeader` |
| Chave | `keyExtractor` | `keyExtractor` |

> [!tip] keyExtractor
> Carnaval vem duas vezes com o mesmo `name`, então a chave usa `date + name`.
