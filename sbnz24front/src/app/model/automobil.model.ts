export interface Automobil {
    id: string;
    marka: Marka;
    tip: TipVozila;
    model: string;
    opis: string;
    godiste: number;
    cena: number;
    prodavac: string;
}

export enum Marka {
    Audi = 'AUDI',
    BMW = 'BMW',
    Chevrolet = 'CHEVROLET'
}

export enum TipVozila {
    Hatchback = 'HATCHBACK',
    Limuzina = 'LIMUZINA',
    Karavan = 'KARAVAN'
}