import { useState } from 'react';
import { Text, FlatList } from 'react-native';
import Tela from './Tela';
import Campo from './Campo';
import Checkbox from './Checkbox';
import Botao from './Botao';
import ItemRanking from './ItemRanking';

export default function Ranking({ voltar }) {
  const [anoInicio, setAnoInicio] = useState(String(new Date().getFullYear()));
  const [anoFim, setAnoFim] = useState(String(new Date().getFullYear() + 10));
  const [incluirEstado, setIncluirEstado] = useState(false);
  const [uf, setUf] = useState('RS');
  const [ranking, setRanking] = useState([]);
  const [mensagem, setMensagem] = useState('');

  function diaDaSemana(data) {
    return new Date(data + 'T12:00:00').getDay();
  }

  function buscar() {
    const inicio = Number(anoInicio);
    const fim = Number(anoFim);

    if (fim < inicio || fim - inicio > 30) {
      setMensagem('Escolha um intervalo de até 30 anos');
      return;
    }

    const anos = [];
    for (let ano = inicio; ano <= fim; ano++) {
      anos.push(ano);
    }

    let parametro = '';
    if (incluirEstado) {
      parametro = '?uf=' + uf.toUpperCase();
    }

    setMensagem('Carregando...');

    const requisicoes = anos.map((ano) =>
      fetch('https://brasilapi.com.br/api/feriados/v1/' + ano + parametro).then((resposta) => resposta.json())
    );

    Promise.all(requisicoes)
      .then((respostas) => {
        if (respostas[0].message) {
          setRanking([]);
          setMensagem(respostas[0].message);
          return;
        }

        const lista = respostas.map((feriados, i) => {
          const feriadoes = feriados.filter((feriado) => {
            const dia = diaDaSemana(feriado.date);
            return dia == 1 || dia == 2 || dia == 4 || dia == 5;
          });

          const diaUtil = feriados.filter((feriado) => {
            const dia = diaDaSemana(feriado.date);
            return dia != 0 && dia != 6;
          });

          const desperdicados = feriados.filter((feriado) => {
            const dia = diaDaSemana(feriado.date);
            return dia == 0 || dia == 6;
          });

          return {
            ano: anos[i],
            feriadoes: feriadoes.length,
            diaUtil: diaUtil.length,
            desperdicados: desperdicados.length,
          };
        });

        lista.sort((a, b) => b.feriadoes - a.feriadoes);

        setRanking(lista);
        setMensagem('Melhor ano para folgar: ' + lista[0].ano + '. Pior: ' + lista[lista.length - 1].ano);
      })
      .catch(() => {
        setRanking([]);
        setMensagem('Erro ao buscar os feriados');
      });
  }

  return (
    <Tela titulo="Ranking de anos" voltar={voltar}>
      <Campo label="Do ano" valor={anoInicio} funcao={setAnoInicio} teclado="numeric" maxLength={4} />
      <Campo label="Até o ano" valor={anoFim} funcao={setAnoFim} teclado="numeric" maxLength={4} />
      <Checkbox label="Incluir feriados estaduais" marcado={incluirEstado} funcao={setIncluirEstado} />
      <Campo label="Estado (UF)" valor={uf} funcao={setUf} capitalizar="characters" maxLength={2} editavel={incluirEstado} />

      <Botao type="success" text="Ranquear" funcao={buscar} shadow="on" />
      <Text style={{ color: '#2e3440', fontWeight: 'bold', marginBottom: 5 }}>{mensagem}</Text>

      <FlatList
        style={{ flex: 1 }}
        data={ranking}
        keyExtractor={(item) => String(item.ano)}
        renderItem={({ item, index }) => (
          <ItemRanking
            posicao={index + 1}
            ano={item.ano}
            feriadoes={item.feriadoes}
            diaUtil={item.diaUtil}
            desperdicados={item.desperdicados}
          />
        )}
      />
    </Tela>
  );
}
