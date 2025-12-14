import { ComponentFixture, TestBed } from '@angular/core/testing';

import { FavoritiFormaComponent } from './favoriti-forma.component';

describe('FavoritiFormaComponent', () => {
  let component: FavoritiFormaComponent;
  let fixture: ComponentFixture<FavoritiFormaComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [FavoritiFormaComponent]
    })
    .compileComponents();
    
    fixture = TestBed.createComponent(FavoritiFormaComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
