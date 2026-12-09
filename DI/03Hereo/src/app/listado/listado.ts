import { Component } from '@angular/core';
import { Heroe } from '../heroe/heroe';
import { NgClass } from '@angular/common';
@Component({
  imports: [NgClass],
  selector: 'app-listado',
  styleUrl: './listado.css',
  templateUrl: './listado.html',
})
export class Listado {
  heroes = ['1', '2', '3', '4'];
  heroeborado: string = '';
  estado: string = 'exito';
  activo: boolean = true;
  BorrarTodos() {
    this.heroeborado = '-1';
    this.heroes = [];
  }
  BorrarUltimo() {
    if (this.heroes.length > 0) {
      this.heroeborado = this.heroes[this.heroes.length - 1];
      this.heroeborado = this.heroes.pop()!;
    }
  }
  BorrarPrimero() {
    if (this.heroes.length > 0) {
      this.heroeborado = this.heroes[0];
      this.heroes.shift();
    }
  }
}
