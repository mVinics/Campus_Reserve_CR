export interface Reserva {
  id: number;

  usuarioId: number;
  usuarioNome: string;
  usuarioEmail: string;

  salaId: number;
  salaNome: string;

  inicio: string;
  fim: string;

  quantidadeParticipantes: number;

  justificativa: string | null;

  status:
    | 'PENDENTE'
    | 'APROVADA'
    | 'REJEITADA'
    | 'CANCELADA'
    | 'CONCLUIDA';
}