import { ProfilDTO } from '../model/registracija.model';

export interface Objava{
    tekst: string;
    lajkovi: number;
    hashtagovi: string[];
    prijava : string;
    datum : Date;
    profil : string;
}