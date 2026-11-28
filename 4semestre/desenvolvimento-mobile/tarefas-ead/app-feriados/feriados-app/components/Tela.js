import { View, Text } from 'react-native';
import Botao from './Botao';

export default function Tela({ titulo, voltar, children }) {
  return (
    <View style={{ flex: 1, backgroundColor: '#eceff4', paddingHorizontal: 20, paddingTop: 50 }}>
      <Text style={{ fontSize: 24, fontWeight: 'bold', color: '#2e3440', marginBottom: 10 }}>{titulo}</Text>
      {children}
      <Botao type="secondary" size="small" text="Voltar" funcao={voltar} />
    </View>
  );
}
