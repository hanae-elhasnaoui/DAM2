import { Component, numberAttribute, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { Dados } from './dados/dados';
import { PercentPipe } from '@angular/common';

@Component({
  imports: [Dados,PercentPipe],
  selector: 'app-root',
  styleUrl: './app.css',
  templateUrl: './app.html',
})
export class App {
  protected readonly title = signal('Tresdados');

  dadosarray: number[] = [0, 0, 0, 0, 0, 0, 0, 0];
  haTirado = false;
  hasganado = false;
  numeros: number[] = [1, 2, 3, 4, 5, 6];
  generatNumber(): number {
    return Math.floor(Math.random() * 6) + 1;
  }

  tirarDados() {
    this.dadosarray = [];
    for (let i = 0; i < 8; i++) {
      const valor = this.generatNumber();
      this.dadosarray.push(valor);
    }
    this.haTirado = true;
  }

  comprobarDados(): boolean {
    for (let i = 0; i < this.dadosarray.length - 1; i++) {
      if (this.dadosarray[i] !== this.dadosarray[i + 1]) {
        return false;
      }
    }

    return true;
  }

  contarNumero(numero: number): number {
    let contador = 0;

    for (let i = 0; i < this.dadosarray.length; i++) {
      if (numero == this.dadosarray[i]) {
        contador = contador + 1;
      }
    }

    return contador;
  }

  calcularPorcentaje(numero: number): number {
    let porcentaje = 0;
    if (this.dadosarray.length !== 0) {
      const cont: number = this.contarNumero(numero);
      porcentaje = cont / this.dadosarray.length;
    }
    return porcentaje;
  }

 
}
