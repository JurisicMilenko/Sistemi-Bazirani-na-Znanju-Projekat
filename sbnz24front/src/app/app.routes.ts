import { Routes } from '@angular/router';
import { authGuard } from './auth.guard';
import { HomeComponent } from './home/home.component';
import { LoginComponent } from './login/login.component';
import { RegistrationComponent } from './registration/registration.component';
import { ObjavaCreationComponent } from './objava-napravi/objava-napravi.component';
import { FriendComponent } from './friends/friends.component';

import { PreporuceniAranzmaniComponent } from './preporuceni-aranzmani/preporuceni-aranzmani.component';
import { RezervacijaDetaljiComponent } from './rezervacija-detalji/rezervacija-detalji.component';
import { IznajmljivanjaComponent } from './iznajmljivanja/iznajmljivanja.component';

export const routes: Routes = [
    {path: '', component: HomeComponent, canActivate:[authGuard]},
    {path: 'login', component: LoginComponent},
    {path: 'registration', component: RegistrationComponent},
    {path: 'post creation', component: ObjavaCreationComponent},
    {path: 'add friend', component: FriendComponent},

];
