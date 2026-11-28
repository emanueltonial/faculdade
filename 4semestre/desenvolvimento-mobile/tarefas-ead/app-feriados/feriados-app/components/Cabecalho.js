import { Text } from 'react-native';

export default function Cabecalho({ texto, cor = '#2e3440' }) {
  return (
    <Text
      style={{
        backgroundColor: '#d8dee9',
        color: cor,
        fontSize: 16,
        fontWeight: 'bold',
        padding: 8,
        borderRadius: 6,
        marginTop: 10,
      }}
    >
      {texto}
    </Text>
  );
}
