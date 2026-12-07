import { ComponentFixture, TestBed } from '@angular/core/testing';

import { RecursosAdmin } from './recursos-admin';

describe('RecursosAdmin', () => {
  let component: RecursosAdmin;
  let fixture: ComponentFixture<RecursosAdmin>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [RecursosAdmin],
    }).compileComponents();

    fixture = TestBed.createComponent(RecursosAdmin);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
