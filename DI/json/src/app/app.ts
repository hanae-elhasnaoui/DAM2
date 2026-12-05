import { Component, inject, OnInit, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { Service } from './sevices/service';
import { Productos } from './models/productos';

@Component({
  imports: [RouterOutlet],
  providers: [Service],
  selector: 'app-root',
  styleUrl: './app.css',
  templateUrl: './app.html',
})
export class App implements OnInit {
  protected readonly title = signal('json');
  servicio = inject(Service);
  prodctos = signal<Productos[]>([]);
  ngOnInit(): void {
    this.servicio.cargarProductos().subscribe((arg) => (this.prodctos.set(arg)));
  }
}
