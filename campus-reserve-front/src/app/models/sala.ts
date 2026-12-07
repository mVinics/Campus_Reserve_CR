export interface Sala {
  id: number;
  nome: string;
  descricao: string | null;
  capacidade: number;
  tipo: 'SALA' | 'LABORATORIO' | 'AUDITORIO';
  status: 'DISPONIVEL' | 'INDISPONIVEL' | 'MANUTENCAO';
}