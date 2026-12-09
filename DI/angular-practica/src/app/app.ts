import { Component, signal } from '@angular/core';
import { Heroe } from './heroe/heroe';

@Component({
  imports: [ Heroe ],
  selector: 'app-root',
  styleUrl: './app.css',
  templateUrl: './app.html',
})
export class App {
  protected readonly title = signal('angular-practica');

  nombre :string ='hanae';
  edad:number =27;
  mensajeError: string = '';
ultimoBorrado: number | undefined = undefined;
  sueldo:number [] = [1000, 1500, 2000];

  sumarSueldo():number{
    let total:number = 0; 
    for(let i=0; i<this.sueldo.length; i++){

      total += this.sueldo[i];
    }
    return total;
  }

  sumarSueldo2():number{
    let total:number = 0;
    for(const sueldo of this.sueldo){
      total += sueldo;
    }
    return total;
  }
  sumarSueldo3():number{

    let total:number = 0;

    this.sueldo.forEach(element => {

      total=element+total;
      
    });
    return total
  }

  borrarSueldo():void{

    this.sueldo =[];

  }
anadirSueldo(cantidad:number):void{

 if (Number.isFinite(cantidad) && cantidad >= 0) {
    this.sueldo.push(cantidad);
    this.mensajeError = '';
  } else {
    this.mensajeError = 'Introduce un sueldo válido';
  }}


  borrarUltimo(): void{
      this.ultimoBorrado=this.sueldo.pop();

    
  }
}
