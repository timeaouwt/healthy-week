import { TestBed } from '@angular/core/testing';

import { ShoppingListGeneratorService } from './shopping-list-generator.service';

describe('ShoppingListGeneratorService', () => {
  let service: ShoppingListGeneratorService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ShoppingListGeneratorService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
