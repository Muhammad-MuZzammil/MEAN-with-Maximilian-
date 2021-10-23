import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { LimittypeComponent } from './components/limittype/limittype/limittype.component';

const routes: Routes = [
  { path: '', redirectTo: 'tab', pathMatch: 'full' },
  { path: 'taa', component: LimittypeComponent }
];

@NgModule({
  imports: [RouterModule.forChild(routes)],
  exports: [RouterModule]
})
export class BusinessPolicyRoutingModule {}
