import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';

import { RegionGridComponent } from './components/region/region-grid/region-grid.component';

const routes: Routes = [
  { path: '', redirectTo: 'tab', pathMatch: 'full' },
  { path: 'taa', component: RegionGridComponent }
];

@NgModule({
  imports: [RouterModule.forChild(routes)],
  exports: [RouterModule]
})
export class SetupRoutingModule {}
