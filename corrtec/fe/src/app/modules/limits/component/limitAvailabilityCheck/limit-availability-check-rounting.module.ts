import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { AuthGuard } from 'app/guards/auth.guard';
import { CanDeactivateGuard } from 'app/guards/can-deactivate.guard';
import { RouterModule, Routes } from '@angular/router';
import { SlacComponent } from './slac/slac.component';
import { SlacFormComponent } from './slac-form/slac-form.component';

const Routes: Routes = [
  {
    path: 'slac',
    component: SlacComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: SlacFormComponent,
        canActivateChild: [AuthGuard]
      }
    ]
  }
];

@NgModule({
  imports: [RouterModule.forChild(Routes)],
  exports: [RouterModule]
})
export class LimitAvailabilityCheckRountingModule {}
