import { useState } from 'react';
import { Text, FlatList } from 'react-native';
import Tela from './Tela';
import Campo from './Campo';
import Checkbox from './Checkbox';
import Botao from './Botao';
import ItemFeriado from './ItemFeriado';

export default function Chutador({ voltar }) {
  const dias = ['domingo', 'segunda', 'terça', 'quarta', 'quinta', 'sexta', 'sábado'];

  const [data, setData] = useState('');
  const [incluirEstado, setIncluirEstado] = useState(false);
  const [uf, setUf] = useState('RS');
  const [encontrados, setEncontrados] = useState([]);
  const [mensagem, setMensagem] = useState('');

  function verificar() {
    const partes = data.split('/');

    if (partes.length != 3 || partes[0].length != 2 || partes[1].length != 2 || partes[2].length != 4) {
      setEncontrados([]);
      setMensagem('Use o formato dd/mm/aaaa');
      return;
    }

    const dataApi = partes[2] + '-' + partes[1] + '-' + partes[0];
    let url = 'https://brasilapi.com.br/api/feriados/v1/' + partes[2];

    if (incluirEstado) {
      url = url + '?uf=' + uf.toUpperCase();
    }

    setMensagem('Carregando...');

    fetch(url)
      .then((resposta) => resposta.json())
      .then((dados) => {
        if (dados.message) {
          setEncontrados([]);
          setMensagem(dados.message);
          return;
        }

        const doDia = dados.filter((feriado) => feriado.date == dataApi);
        const diaSemana = dias[new Date(dataApi + 'T12:00:00').getDay()];

        setEncontrados(doDia);

        if (doDia.length > 0) {
          setMensagem('É feriado!');
        } else {
          setMensagem('Não é feriado, é só uma ' + diaSemana + ' normal');
        }
      })
      .catch(() => {
        setEncontrados([]);
        setMensagem('Erro ao buscar os feriados');
      });
  }

  return (
    <Tela titulo="Chutador de feriados" voltar={voltar}>
      <Campo label="Data" valor={data} funcao={setData} placeholder="dd/mm/aaaa" maxLength={10} />
      <Checkbox label="Considerar feriados estaduais" marcado={incluirEstado} funcao={setIncluirEstado} />
      <Campo label="Estado (UF)" valor={uf} funcao={setUf} capitalizar="characters" maxLength={2} editavel={incluirEstado} />

      <Botao type="success" text="É feriado?" funcao={verificar} shadow="on" />
      <Text style={{ color: '#2e3440', fontSize: 18, fontWeight: 'bold', textAlign: 'center', marginBottom: 5 }}>
        {mensagem}
      </Text>

      <FlatList
        style={{ flex: 1 }}
        data={encontrados}
        keyExtractor={(item) => item.date + item.name}
        renderItem={({ item }) => <ItemFeriado data={item.date} nome={item.name} tipo={item.type} />}
      />
    </Tela>
  );
}
