import { useState } from 'react';
import { Text, SectionList } from 'react-native';
import Tela from './Tela';
import Campo from './Campo';
import Checkbox from './Checkbox';
import Botao from './Botao';
import ItemFeriado from './ItemFeriado';
import Cabecalho from './Cabecalho';

export default function Feriadometro({ voltar }) {
  const [ano, setAno] = useState(String(new Date().getFullYear()));
  const [incluirEstado, setIncluirEstado] = useState(false);
  const [uf, setUf] = useState('RS');
  const [secoes, setSecoes] = useState([]);
  const [mensagem, setMensagem] = useState('');

  function diaDaSemana(data) {
    return new Date(data + 'T12:00:00').getDay();
  }

  function buscar() {
    let url = 'https://brasilapi.com.br/api/feriados/v1/' + ano;

    if (incluirEstado) {
      url = url + '?uf=' + uf.toUpperCase();
    }

    setMensagem('Carregando...');

    fetch(url)
      .then((resposta) => resposta.json())
      .then((dados) => {
        if (dados.message) {
          setSecoes([]);
          setMensagem(dados.message);
          return;
        }

        const segundaSexta = dados.filter((feriado) => diaDaSemana(feriado.date) == 1 || diaDaSemana(feriado.date) == 5);
        const tercaQuinta = dados.filter((feriado) => diaDaSemana(feriado.date) == 2 || diaDaSemana(feriado.date) == 4);
        const domingo = dados.filter((feriado) => diaDaSemana(feriado.date) == 0);

        setSecoes([
          { title: 'Segunda ou sexta: fim de semana de 3 dias', cor: '#a3be8c', extra: '3 dias de folga', data: segundaSexta },
          { title: 'Terça ou quinta: dá pra emendar', cor: '#5e81ac', extra: '4 dias de folga emendando', data: tercaQuinta },
          { title: 'Desperdiçados: caem no domingo', cor: '#bf616a', extra: 'perdido no domingo', data: domingo },
        ]);

        setMensagem(segundaSexta.length + tercaQuinta.length + ' feriadões e ' + domingo.length + ' desperdiçados');
      })
      .catch(() => {
        setSecoes([]);
        setMensagem('Erro ao buscar os feriados');
      });
  }

  return (
    <Tela titulo="Feriadômetro" voltar={voltar}>
      <Campo label="Ano" valor={ano} funcao={setAno} teclado="numeric" maxLength={4} />
      <Checkbox label="Incluir feriados estaduais" marcado={incluirEstado} funcao={setIncluirEstado} />
      <Campo label="Estado (UF)" valor={uf} funcao={setUf} capitalizar="characters" maxLength={2} editavel={incluirEstado} />

      <Botao type="primary" text="Calcular" funcao={buscar} shadow="on" />
      <Text style={{ color: '#4c566a', marginBottom: 5 }}>{mensagem}</Text>

      <SectionList
        style={{ flex: 1 }}
        sections={secoes}
        keyExtractor={(item) => item.date + item.name}
        renderSectionHeader={({ section }) => <Cabecalho texto={section.title + ' (' + section.data.length + ')'} cor={section.cor} />}
        renderItem={({ item, section }) => (
          <ItemFeriado data={item.date} nome={item.name} tipo={item.type} extra={section.extra} />
        )}
      />
    </Tela>
  );
}
