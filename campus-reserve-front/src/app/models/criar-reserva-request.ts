export interface CriarReservaRequest {
  salaId: number;
  inicio: string;
  fim: string;
  quantidadeParticipantes: number;
  justificativa: string | null;
}