import { useState } from 'react';
import { View, Text } from 'react-native';
import Botao from './components/Botao';
import Nacionais from './components/Nacionais';
import Estaduais from './components/Estaduais';
import Moveis from './components/Moveis';
import Chutador from './components/Chutador';
import Feriadometro from './components/Feriadometro';
import Ranking from './components/Ranking';

export default function App() {
  const [tela, setTela] = useState('menu');

  function voltar() {
    setTela('menu');
  }

  if (tela == 'nacionais') return <Nacionais voltar={voltar} />;
  if (tela == 'estaduais') return <Estaduais voltar={voltar} />;
  if (tela == 'moveis') return <Moveis voltar={voltar} />;
  if (tela == 'chutador') return <Chutador voltar={voltar} />;
  if (tela == 'feriadometro') return <Feriadometro voltar={voltar} />;
  if (tela == 'ranking') return <Ranking voltar={voltar} />;

  return (
    <View style={{ flex: 1, backgroundColor: '#eceff4', justifyContent: 'center', padding: 20 }}>
      <Text style={{ fontSize: 30, fontWeight: 'bold', color: '#2e3440', textAlign: 'center' }}>Feriados BR</Text>
      <Text style={{ color: '#4c566a', textAlign: 'center', marginBottom: 20 }}>dados da BrasilAPI</Text>

      <Botao type="primary" size="large" text="Feriados do ano" funcao={() => setTela('nacionais')} shadow="on" />
      <Botao type="primary" size="large" text="Feriados estaduais" funcao={() => setTela('estaduais')} shadow="on" />
      <Botao type="primary" size="large" text="Feriados móveis" funcao={() => setTela('moveis')} shadow="on" />
      <Botao type="success" size="large" text="Chutador de feriados" funcao={() => setTela('chutador')} shadow="on" />
      <Botao type="success" size="large" text="Feriadômetro" funcao={() => setTela('feriadometro')} shadow="on" />
      <Botao type="error" size="large" text="Ranking de anos" funcao={() => setTela('ranking')} shadow="on" />
    </View>
  );
}
