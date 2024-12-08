import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ShoppingListCreatorPageComponent } from './shopping-list-creator-page.component';

describe('ShoppingListCreatorPageComponent', () => {
  let component: ShoppingListCreatorPageComponent;
  let fixture: ComponentFixture<ShoppingListCreatorPageComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ShoppingListCreatorPageComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ShoppingListCreatorPageComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
