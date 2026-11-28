import { View, Text } from 'react-native';

export default function ItemRanking({ posicao, ano, feriadoes, diaUtil, desperdicados }) {
  const cores = {
    1: '#ebcb8b',
    2: '#d8dee9',
    3: '#d08770',
  };

  return (
    <View
      style={{
        flexDirection: 'row',
        alignItems: 'center',
        backgroundColor: '#ffffff',
        borderRadius: 10,
        padding: 12,
        marginVertical: 5,
      }}
    >
      <View
        style={{
          width: 44,
          height: 44,
          borderRadius: 22,
          backgroundColor: cores[posicao] || '#eceff4',
          justifyContent: 'center',
          alignItems: 'center',
          marginRight: 12,
        }}
      >
        <Text style={{ fontWeight: 'bold', color: '#2e3440' }}>{posicao}º</Text>
      </View>

      <View style={{ flex: 1 }}>
        <Text style={{ fontSize: 18, fontWeight: 'bold', color: '#2e3440' }}>{ano}</Text>
        <Text style={{ color: '#a3be8c' }}>{feriadoes} feriadões</Text>
        <Text style={{ color: '#5e81ac' }}>{diaUtil} feriados em dia útil</Text>
        <Text style={{ color: '#bf616a' }}>{desperdicados} desperdiçados no fim de semana</Text>
      </View>
    </View>
  );
}
