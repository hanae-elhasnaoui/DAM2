import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { Heroe } from './heroe/heroe';
import { Listado } from './listado/listado';

@Component({
  imports: [RouterOutlet ,Heroe,Listado],
  selector: 'app-root',
  styleUrl: './app.css',
  templateUrl: './app.html',
})
export class App {
  protected readonly title = signal('Hereo');

  nombrerecibido=""

  reciberNombre(nombre :string){

    this.nombrerecibido=nombre
  }
  


}
