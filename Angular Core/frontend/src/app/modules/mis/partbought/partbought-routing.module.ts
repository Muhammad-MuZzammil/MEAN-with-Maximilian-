import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { PartboughtComponent } from './partbought/partbought.component';
import { AuthGuard } from 'app/guards/auth.guard';
import { PartboughtAllDetailComponent } from './partbought-all-detail/partbought-all-detail.component';
import { RouterModule, Routes } from '@angular/router';

const Routes: Routes = [
  {
    path: 'pb',
    component: PartboughtComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: 'partboughtAllDetail',
        pathMatch: 'full',
        component: PartboughtAllDetailComponent
      }
    ]
  }
];

@NgModule({
  imports: [RouterModule.forChild(Routes)],
  exports: [RouterModule]
})
export class PartboughtRoutingModule {}
