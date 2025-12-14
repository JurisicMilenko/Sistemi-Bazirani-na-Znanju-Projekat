import { Izlet } from "./izlet.model";
import { TerminRezervacija } from "./terminRezervacije.model";

export interface RezervacijaKlijentFull {
    id: string;
    klijentId: string;
    aranzmanId: string;
    nazivAutomobila?: string;
    izleti: Izlet[];
    tipRez: string;
    brojGostiju: number;
    cenaUkupna: number;
    cenaSaPopustom:number;
    termin: TerminRezervacija;
}
