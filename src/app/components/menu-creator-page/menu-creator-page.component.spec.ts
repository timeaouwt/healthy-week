import { ComponentFixture, TestBed } from '@angular/core/testing';

import { MenuCreatorPageComponent } from './menu-creator-page.component';

describe('MenuCreatorPageComponent', () => {
  let component: MenuCreatorPageComponent;
  let fixture: ComponentFixture<MenuCreatorPageComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [MenuCreatorPageComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(MenuCreatorPageComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
