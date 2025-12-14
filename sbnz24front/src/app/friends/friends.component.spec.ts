import { ComponentFixture, TestBed } from '@angular/core/testing';

import { FriendComponent } from './friends.component';

describe('RegistrationComponent', () => {
  let component: FriendComponent;
  let fixture: ComponentFixture<FriendComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [FriendComponent]
    })
    .compileComponents();
    
    fixture = TestBed.createComponent(FriendComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
