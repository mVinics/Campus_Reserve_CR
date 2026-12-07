export interface Recurso {
  id: number;
  nome: string;
  descricao: string | null;
  quantidade: number;
  salaId: number;
  salaNome: string;
}