export interface Note {
  id?: number;
  title: string;
  description: string;
  userId: number;
}

export interface NotePage {
  content: Note[];
  totalPages: number;
  number: number;
}
