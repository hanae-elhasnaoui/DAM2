import { Component, EventEmitter, Output } from '@angular/core';

@Component({
  imports: [],
  selector: 'app-heroe',
  styleUrl: './heroe.css',
  templateUrl: './heroe.html',
})
export class Heroe {
 
  private _nombre: string = 'Ironman';
  private _edad: number = 25;

  get nombreMayusculas(): string {
    return this._nombre.toUpperCase();
  }
  get cambiarNombre(): string {
  return this.nombre = 'Spiderman';
 }
 cambiarEdad(): void {
  this.edad = 30;
  console.log(this.edad)
}
  public get nombre(): string {
    return this._nombre;
  }
   public get edad(): number {
    return this._edad;
  }

  public set nombre(value: string) {
    this._nombre = value;
  }

  public set edad(value: number) {
    this._edad = value;
  }

}
