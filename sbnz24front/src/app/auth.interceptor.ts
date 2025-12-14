import { HttpInterceptorFn } from '@angular/common/http';
import { window } from 'rxjs';

export const authInterceptor: HttpInterceptorFn = (req, next) => {
  const jwtToken = getJwtToken();
  if (jwtToken) {
    var cloned = req.clone({
      setHeaders: {
        Authorization: `Bearer ${jwtToken}`,
      },
    });

  return next(cloned);
  }
  return next(req);
}; 

function getJwtToken(): string | null {  
 let tokens: string = localStorage.getItem('JWT_TOKEN')!;
 if(!tokens || tokens == "null") return null;
 const token= JSON.parse(tokens).access_token;
 return token;
}
