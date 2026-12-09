import { HttpClient } from '@angular/common/http';
import { inject, Injectable} from '@angular/core';
import { Productos } from '../models/productos';

@Injectable()
export class Service {

    http:HttpClient=inject(HttpClient)

    cargarProductos(){
        return this.http.get<Productos[]>('/productos.json')
    }
}
