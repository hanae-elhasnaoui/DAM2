import { Component } from '@angular/core';

@Component({
  imports: [],
  selector: 'app-heroe',
  styleUrl: './heroe.css',
  templateUrl: './heroe.html',
})
export class Heroe {

  nombre: string = 'Ironman';
  edad: number = 45;
cambiarNombre(): void {
  this.nombre = 'Spiderman';
}
}
