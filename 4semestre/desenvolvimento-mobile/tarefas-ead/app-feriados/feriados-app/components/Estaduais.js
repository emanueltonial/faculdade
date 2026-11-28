import { useState } from 'react';
import { Text, SectionList } from 'react-native';
import Tela from './Tela';
import Campo from './Campo';
import Botao from './Botao';
import ItemFeriado from './ItemFeriado';
import Cabecalho from './Cabecalho';

export default function Estaduais({ voltar }) {
  const ufs = [
    'AC', 'AL', 'AM', 'AP', 'BA', 'CE', 'DF', 'ES', 'GO', 'MA', 'MG', 'MS', 'MT', 'PA',
    'PB', 'PE', 'PI', 'PR', 'RJ', 'RN', 'RO', 'RR', 'RS', 'SC', 'SE', 'SP', 'TO',
  ];

  const [ano, setAno] = useState(String(new Date().getFullYear()));
  const [filtro, setFiltro] = useState('');
  const [secoes, setSecoes] = useState([]);
  const [mensagem, setMensagem] = useState('');

  const secoesFiltradas = secoes.filter((secao) => filtro == '' || secao.title == filtro.toUpperCase());

  function buscar() {
    setMensagem('Carregando...');

    const requisicoes = ufs.map((uf) =>
      fetch('https://brasilapi.com.br/api/feriados/v1/' + ano + '?uf=' + uf).then((resposta) => resposta.json())
    );

    Promise.all(requisicoes)
      .then((respostas) => {
        if (respostas[0].message) {
          setSecoes([]);
          setMensagem(respostas[0].message);
          return;
        }

        const lista = respostas.map((resposta, i) => ({
          title: ufs[i],
          data: resposta.filter((feriado) => feriado.type == 'state'),
        }));

        const comFeriados = lista.filter((secao) => secao.data.length > 0);

        setSecoes(comFeriados);
        setMensagem(comFeriados.length + ' estados com feriado estadual');
      })
      .catch(() => {
        setSecoes([]);
        setMensagem('Erro ao buscar os feriados');
      });
  }

  return (
    <Tela titulo="Feriados estaduais" voltar={voltar}>
      <Campo label="Ano" valor={ano} funcao={setAno} teclado="numeric" maxLength={4} />
      <Campo label="Filtrar UF" valor={filtro} funcao={setFiltro} placeholder="vazio = todos" capitalizar="characters" maxLength={2} />

      <Botao type="primary" text="Buscar" funcao={buscar} shadow="on" />
      <Text style={{ color: '#4c566a', marginBottom: 5 }}>{mensagem}</Text>

      <SectionList
        style={{ flex: 1 }}
        sections={secoesFiltradas}
        ListEmptyComponent={secoes.length > 0 ? <Text style={{ color: '#bf616a' }}>Nenhum feriado para essa UF</Text> : null}
        keyExtractor={(item) => item.date + item.name}
        renderSectionHeader={({ section }) => <Cabecalho texto={section.title} cor="#b48ead" />}
        renderItem={({ item }) => <ItemFeriado data={item.date} nome={item.name} tipo={item.type} />}
      />
    </Tela>
  );
}
