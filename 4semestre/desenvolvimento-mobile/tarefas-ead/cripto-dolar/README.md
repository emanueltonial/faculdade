# Proposta de Projeto Final: CriptoDólar

> [!info] Contexto
> Projeto final da disciplina de Desenvolvimento Mobile (ADS, IFRS Campus Erechim).
> App **100% front-end** em React Native + Expo, sem backend: as requisições saem direto do celular para as APIs externas.

## Objetivo

App mobile que cruza o preço das principais criptomoedas (BTC, ETH, SOL etc.) com a força do dólar americano, para mostrar se as criptos seguem ou contrariam a tendência do dólar.

O usuário escolhe uma cripto e um período (30, 90 ou 180 dias) e o app mostra:

- gráfico com as duas séries normalizadas (base 100) sobrepostas, para comparar a tendência
- variação percentual de cada uma no período
- correlação (Pearson) entre os retornos diários, com uma frase simples, tipo *"BTC andou na direção contrária do dólar nos últimos 90 dias"*
- preço da cripto convertido para reais, usando a cotação USD/BRL

## Recursos do React Native / Expo

| Recurso | Uso no app |
|---|---|
| **Expo Router** (tabs + stack) | Abas: Dashboard, Comparar, Favoritos, Configurações |
| **FlatList** + pull-to-refresh | Lista de criptos com preço e variação em 24h |
| **AsyncStorage** | Cache das respostas das APIs (com timestamp) e lista de criptos favoritas |
| **expo-secure-store** | Guardar a chave da API da FRED que o usuário digita em Configurações |
| **Lib de gráficos** (react-native-gifted-charts ou victory-native) | Gráfico de linha comparando as duas séries |
| **Variáveis `EXPO_PUBLIC_`** | Chave de teste da FRED usada na apresentação |
| **@react-native-community/netinfo** (opcional) | Mostrar dados do cache quando estiver offline |

## Integração das APIs

> [!note] Sem backend
> Todo o processamento (alinhar datas, normalizar, calcular correlação) e a persistência (AsyncStorage) acontecem no próprio dispositivo.

1. **Binance**: busca os candles diários (`GET /api/v3/klines`, intervalo `1d`) do par escolhido (ex: `BTCUSDT`), usando o preço de fechamento de cada dia. Usa o domínio público `data-api.binance.vision`, que não exige chave.
2. **FRED**: busca as séries no endpoint `GET /fred/series/observations`:
   - `DTWEXBGS`: índice do dólar ponderado pelo comércio (Broad), diário
   - `DEXBZUS`: cotação BRL por USD, diária
3. **Alinhamento**: cripto negocia todo dia e o dólar só em dias úteis, então fins de semana e feriados ficam de fora. Depois o app calcula os retornos diários, normaliza as séries e calcula a correlação.
4. **Cache**: tudo vai para o AsyncStorage. A FRED atualiza no máximo uma vez por dia, então o app só busca de novo se o cache tiver mais de algumas horas.

## Comparação das APIs

### Lado das criptos

| API | Chave | Limite | Observação |
|---|---|---|---|
| **Binance** ✅ | Não precisa para dados de mercado | Por peso de requisição, bem folgado | Domínio `data-api.binance.vision` só para dados públicos. Também tem WebSocket (`data-stream.binance.vision`) se quiser preço ao vivo |

### Lado do dólar (APIs dos EUA)

| API | Origem | Chave | Limite grátis | Dados úteis | Frequência | Veredito |
|---|---|---|---|---|---|---|
| **FRED** | Federal Reserve Bank of St. Louis | Sim, grátis | 120 req/min por chave | Índice do dólar (`DTWEXBGS`) e USD/BRL (`DEXBZUS`) | Diária (dias úteis) | ✅ **Escolhida** |
| **Alpha Vantage** | Empresa americana | Sim, grátis | 25 req/dia, 5 req/min | Câmbio (`FX_DAILY`), ações, cripto | Diária / intraday | ⚠️ Plano B, limite baixo e só 100 pontos na chave grátis |
| **Treasury Fiscal Data** | Departamento do Tesouro dos EUA | Não precisa | Sem limite relevante | Taxas oficiais de câmbio por moeda | Trimestral | ❌ Granularidade grossa demais para comparar com cripto |

> [!success] Por que a FRED
> É a única das três que tem um **índice de força do dólar contra várias moedas** (não só contra uma), é gratuita, oficial e tem limite de sobra para o app. A Alpha Vantage fica de reserva para a cotação USD/BRL caso a FRED esteja com dados atrasados.

## Limitações conhecidas

> [!warning] Chave da FRED no dispositivo
> Como não tem backend, a chave fica no celular. Para não deixar ela fixa no código, o app pede que o usuário cole a própria chave (grátis, sai na hora) na tela de Configurações, e ela fica no SecureStore. Na apresentação uso uma chave de teste via `EXPO_PUBLIC_FRED_KEY`. A Binance não tem esse problema, porque os dados de mercado são públicos.

- **Atraso da FRED**: o índice é publicado com alguns dias de atraso, então os últimos dias do gráfico podem aparecer só com a linha da cripto.
- **Testar no nativo**: rodar pelo Expo Go ou emulador, não pelo modo web, porque no navegador a requisição pode ser bloqueada por CORS.
- **Correlação não é causalidade**: o app mostra se as séries andam juntas, não que uma causa a outra.

## Links

- [Binance: Market Data Only URLs](https://developers.binance.com/legacy-docs/binance-spot-api-docs/faqs/market_data_only)
- [FRED API: series/observations](https://fred.stlouisfed.org/docs/api/fred/series_observations.html)
- [Alpha Vantage: chave grátis e limites](https://www.alphavantage.co/support/)
- [Treasury Fiscal Data: Rates of Exchange](https://fiscaldata.treasury.gov/datasets/treasury-reporting-rates-exchange/)
- [Expo: AsyncStorage](https://docs.expo.dev/develop/user-interface/store-data/#async-storage)
