import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Note, NotePage } from '../models/note.model';

@Injectable({ providedIn: 'root' })
export class NoteService {
  private apiUrl = 'http://localhost:8080/note';
  private headers = new HttpHeaders({
    Authorization: 'Basic ' + btoa('admin:1234')
  });

  constructor(private http: HttpClient) {}

  getUserNotes(userId: number, pageNumber: number, pageSize: number): Observable<NotePage> {
    return this.http.get<NotePage>(
      this.apiUrl + '/get-user-notes/' + userId + '?pageNumber=' + pageNumber + '&pageSize=' + pageSize,
      { headers: this.headers }
    );
  }

  createNote(note: Note): Observable<Note> {
    return this.http.post<Note>(this.apiUrl + '/create', note, {
      headers: this.headers
    });
  }
}
