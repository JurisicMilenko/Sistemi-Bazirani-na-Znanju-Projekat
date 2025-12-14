import { IzletTip } from "./izlet-tip.model";
import { Lokacija } from "./lokacija.model";

export interface Favoriti {
    lokacije: Lokacija[];
    izleti: IzletTip[];
}