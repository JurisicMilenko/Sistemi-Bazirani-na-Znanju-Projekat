import { Izlet } from "./izlet.model";
import { Lokacija } from "./lokacija.model";
import { Ocena } from "./ocena.model";

export interface Aranzman {
    id?: string;
    naziv: string;
    lokacija: Lokacija;
    cena: number;
    prosecnaOcena?: number;
    izleti: Izlet[];
    ocene?: Ocena[];
  }