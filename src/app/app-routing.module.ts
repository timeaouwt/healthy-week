import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { HomePageComponent } from './components/home-page/home-page.component';
import { RecipesPageComponent } from './components/recipes-page/recipes-page.component';
import { MenuCreatorPageComponent } from './components/menu-creator-page/menu-creator-page.component';
import { ShoppingListCreatorPageComponent } from './components/shopping-list-creator-page/shopping-list-creator-page.component';
import { LoginPageComponent } from './components/login-page/login-page.component';
import { NotFoundPageComponent } from './components/not-found-page/not-found-page.component';

export const routes: Routes = [
  { path: '', redirectTo: '/home', pathMatch: 'full' },
  { path: 'home', component: HomePageComponent },
  { path: 'recipes', component: RecipesPageComponent },
  { path: 'menu-creator', component: MenuCreatorPageComponent },
  { path: 'shopping-list-creator', component: ShoppingListCreatorPageComponent },
  { path: 'login', component: LoginPageComponent },
  { path: '**', component: NotFoundPageComponent }
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
