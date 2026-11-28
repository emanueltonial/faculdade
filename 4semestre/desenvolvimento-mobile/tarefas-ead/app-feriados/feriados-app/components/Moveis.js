import { useState } from 'react';
import { Text, FlatList } from 'react-native';
import Tela from './Tela';
import Campo from './Campo';
import Checkbox from './Checkbox';
import Botao from './Botao';
import ItemFeriado from './ItemFeriado';

export default function Moveis({ voltar }) {
  const moveis = ['Carnaval', 'Sexta-feira Santa', 'Páscoa', 'Corpus Christi'];

  const [anoInicio, setAnoInicio] = useState(String(new Date().getFullYear()));
  const [anoFim, setAnoFim] = useState(String(new Date().getFullYear() + 5));
  const [escolhido, setEscolhido] = useState('Carnaval');
  const [feriados, setFeriados] = useState([]);
  const [mensagem, setMensagem] = useState('');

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

    setMensagem('Carregando...');

    const requisicoes = anos.map((ano) =>
      fetch('https://brasilapi.com.br/api/feriados/v1/' + ano).then((resposta) => resposta.json())
    );

    Promise.all(requisicoes)
      .then((respostas) => {
        if (respostas[0].message) {
          setFeriados([]);
          setMensagem(respostas[0].message);
          return;
        }

        const lista = [];
        respostas.forEach((resposta) => {
          resposta.forEach((feriado) => {
            if (feriado.name == escolhido) {
              lista.push(feriado);
            }
          });
        });

        setFeriados(lista);
        setMensagem(escolhido + ' de ' + inicio + ' até ' + fim);
      })
      .catch(() => {
        setFeriados([]);
        setMensagem('Erro ao buscar os feriados');
      });
  }

  return (
    <Tela titulo="Feriados móveis" voltar={voltar}>
      <Campo label="Do ano" valor={anoInicio} funcao={setAnoInicio} teclado="numeric" maxLength={4} />
      <Campo label="Até o ano" valor={anoFim} funcao={setAnoFim} teclado="numeric" maxLength={4} />

      {moveis.map((nome) => (
        <Checkbox key={nome} label={nome} marcado={escolhido == nome} funcao={() => setEscolhido(nome)} />
      ))}

      <Botao type="primary" text="Buscar" funcao={buscar} shadow="on" />
      <Text style={{ color: '#4c566a', marginBottom: 5 }}>{mensagem}</Text>

      <FlatList
        style={{ flex: 1 }}
        data={feriados}
        keyExtractor={(item) => item.date}
        renderItem={({ item }) => <ItemFeriado data={item.date} nome={item.name} tipo={item.type} />}
      />
    </Tela>
  );
}
