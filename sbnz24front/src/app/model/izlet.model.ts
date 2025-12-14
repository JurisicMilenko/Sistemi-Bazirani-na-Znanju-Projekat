import { IzletTip } from "./izlet-tip.model";
import { Lokacija } from "./lokacija.model";

export interface Izlet {
    id?: string;
    naziv: string;
    cena: number;
    lokacija: Lokacija;
    tip: IzletTip;
    maxOsoba: number;
    datum: Date;
}