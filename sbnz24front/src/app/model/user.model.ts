import { KorisnikTip } from "./korisnikTip.model";

export interface User {
    id: string,
    username: string,
    email: string,
    tip?: KorisnikTip,
}