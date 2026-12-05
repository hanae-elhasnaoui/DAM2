import { Variante } from "./variante"

export interface Productos {

    id:number,
    nombre:string,
    categoria:string
    variantes:Variante[]

}
