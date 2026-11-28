import { useState } from 'react';
import { Text, FlatList } from 'react-native';
import Tela from './Tela';
import Campo from './Campo';
import Checkbox from './Checkbox';
import Botao from './Botao';
import ItemFeriado from './ItemFeriado';

export default function Nacionais({ voltar }) {
  const [ano, setAno] = useState(String(new Date().getFullYear()));
  const [incluirEstado, setIncluirEstado] = useState(false);
  const [uf, setUf] = useState('RS');
  const [mesInicio, setMesInicio] = useState('1');
  const [mesFim, setMesFim] = useState('12');
  const [feriados, setFeriados] = useState([]);
  const [mensagem, setMensagem] = useState('');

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
          setFeriados([]);
          setMensagem(dados.message);
          return;
        }

        const filtrados = dados.filter((feriado) => {
          const mes = Number(feriado.date.split('-')[1]);
          return mes >= Number(mesInicio) && mes <= Number(mesFim);
        });

        setFeriados(filtrados);
        setMensagem(filtrados.length + ' feriados encontrados');
      })
      .catch(() => {
        setFeriados([]);
        setMensagem('Erro ao buscar os feriados');
      });
  }

  return (
    <Tela titulo="Feriados do ano" voltar={voltar}>
      <Campo label="Ano" valor={ano} funcao={setAno} teclado="numeric" maxLength={4} />
      <Campo label="Do mês" valor={mesInicio} funcao={setMesInicio} teclado="numeric" maxLength={2} />
      <Campo label="Até o mês" valor={mesFim} funcao={setMesFim} teclado="numeric" maxLength={2} />
      <Checkbox label="Incluir feriados estaduais" marcado={incluirEstado} funcao={setIncluirEstado} />
      <Campo label="Estado (UF)" valor={uf} funcao={setUf} capitalizar="characters" maxLength={2} editavel={incluirEstado} />

      <Botao type="primary" text="Buscar" funcao={buscar} shadow="on" />
      <Text style={{ color: '#4c566a', marginBottom: 5 }}>{mensagem}</Text>

      <FlatList
        style={{ flex: 1 }}
        data={feriados}
        keyExtractor={(item) => item.date + item.name}
        renderItem={({ item }) => <ItemFeriado data={item.date} nome={item.name} tipo={item.type} />}
      />
    </Tela>
  );
}
