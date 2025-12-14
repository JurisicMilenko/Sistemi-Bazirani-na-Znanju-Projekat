export interface ITableHeader{
    id?: string;
    klijentId: string;
    aranzmanId: string;
    tipRez: string;
    brojGostiju: number;
    cenaUkupna: number;
    cenaSaPopustom:number;
    pocetak:string;
    kraj:string;
}

export interface IDynamicTable{
    headers:ITableHeader[];
    data: any[];
}