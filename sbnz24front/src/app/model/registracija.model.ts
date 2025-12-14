import { Favoriti } from "./favoriti.model";

export interface ProfilDTO{
    ime: string;
    prezime: string;
    mail: string;
    sifra : string;
    lokacija : string;
}

export interface Registracija{
    password: string;
    username: string;
    email: string;
    tip : string;
    ime: string;
    prezime : string;
    favoriti?: Favoriti;
}

export interface RegistracijaResponse{
    uspesnaRegistracija: boolean;
    email:string;
}