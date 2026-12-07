import { ComponentFixture, TestBed } from '@angular/core/testing';

import { DetalheSala } from './detalhe-sala';

describe('DetalheSala', () => {
  let component: DetalheSala;
  let fixture: ComponentFixture<DetalheSala>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [DetalheSala],
    }).compileComponents();

    fixture = TestBed.createComponent(DetalheSala);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
