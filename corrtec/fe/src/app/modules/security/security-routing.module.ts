import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { UserGroupGridComponent } from './components/user-group/user-group-grid/user-group-grid.component';





const routes: Routes = [
  {path: '', redirectTo: 'tab', pathMatch: 'full'},
  {path: 'taa', component: UserGroupGridComponent},
  
];

@NgModule({
  imports: [RouterModule.forChild(routes)],
  exports: [RouterModule]
})

export class SecurityRoutingModule { }
