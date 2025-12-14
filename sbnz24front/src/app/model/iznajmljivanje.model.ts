export interface Iznajmljivanje {
    id?: string;
    autoId: string;
    nazivAutomobila: string;
    korisnikId: string;
    korisnikPunoIme: string;
    vremeZakazivanja: Date;
    vremeOtkazivanja?: Date;
    vremePreuzimanja?: Date;
    vremeRokaZaVracanje: Date;
    vremeVracanja?: Date;
    razlogOtkazivanja?: string;
    stanjeAutomobila?: StanjeAutomobila;
}

export enum StanjeAutomobila {
    ISPRAVAN = 'ISPRAVAN',
    NEISPRAVAN = 'NEISPRAVAN',
    OSTECEN = 'OSTECEN',
}