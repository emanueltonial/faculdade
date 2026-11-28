import { View, Text } from 'react-native';

export default function ItemFeriado({ data, nome, tipo = 'national', extra }) {
  const dias = ['Domingo', 'Segunda', 'Terça', 'Quarta', 'Quinta', 'Sexta', 'Sábado'];

  const cores = {
    national: '#5e81ac',
    state: '#b48ead',
  };

  const tipos = {
    national: 'Nacional',
    state: 'Estadual',
  };

  const diaSemana = dias[new Date(data + 'T12:00:00').getDay()];
  const dataFormatada = data.split('-').reverse().join('/');

  return (
    <View
      style={{
        flexDirection: 'row',
        alignItems: 'center',
        backgroundColor: '#ffffff',
        borderRadius: 10,
        padding: 12,
        marginVertical: 5,
        borderLeftWidth: 5,
        borderLeftColor: cores[tipo],
      }}
    >
      <View style={{ flex: 1 }}>
        <Text style={{ fontSize: 16, fontWeight: 'bold', color: '#2e3440' }}>{nome}</Text>
        <Text style={{ color: '#4c566a', marginTop: 2 }}>
          {dataFormatada} - {diaSemana}
        </Text>
        {extra ? <Text style={{ color: '#4c566a', fontStyle: 'italic', marginTop: 2 }}>{extra}</Text> : null}
      </View>

      <Text style={{ color: cores[tipo], fontWeight: 'bold' }}>{tipos[tipo]}</Text>
    </View>
  );
}
