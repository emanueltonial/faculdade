# APP Cripto Dólar

Minha ideia é pegar dados de um período X (7 dias, 15 dias, 30 dias, 90 dias) das principais criptomoedas via API da Binance (<https://api.binance.com>) e cruzar com dados de alguma API que tenha os dados econômicos dos Estados Unidos, pra mostrar se as criptos acompanham ou vão contra a tendência do dólar.

## Feature principal

O usuário escolhe uma cripto (BTC, ETH, SOL...) e um período, e o app mostra um gráfico com as duas linhas juntas, a da cripto e a do dólar, normalizadas na mesma escala pra dar pra comparar. Junto com o gráfico aparece:

- a variação em % de cada uma no período
- a correlação entre as duas, com uma frase tipo "o BTC foi na direção contrária do dólar nos últimos 30 dias"
- o preço da cripto convertido pra real

## Opções de API

| API | Chave | Limite grátis | O que tem | Frequência |
| --- | --- | --- | --- | --- |
| **FRED** (Fed de St. Louis) | Sim, grátis | 120 req/min | Índice do dólar (DTWEXBGS) e cotação USD/BRL (DEXBZUS) | Diária |
| **Alpha Vantage** | Sim, grátis | 25 req/dia | Câmbio (FX_DAILY), ações | Diária |
| **Treasury Fiscal Data** (Tesouro dos EUA) | Não precisa | Sem limite relevante | Câmbio oficial por moeda | Trimestral |

A **FRED** é a melhor opção, porque é oficial, gratuita, tem limite de sobra e é a única que tem um índice de força do dólar contra diferentes moedas, não só contra uma.

Da Binance vou usar o endpoint `/api/v3/klines` com intervalo de 1 dia, que é público e nao precisa de credenciais.
