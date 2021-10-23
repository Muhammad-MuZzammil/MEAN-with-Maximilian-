import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Routes, RouterModule } from '@angular/router';
import { SecurityAdminComponent } from './security-admin/security-admin.component';
import { SecurityAdminFilterComponent } from './security-admin-filter/security-admin-filter.component';
import { AuthGuard } from 'app/guards/auth.guard';
//import { AuthGuard } from './guards/auth.guard';
const Routes: Routes = [
  {
    path: 'securityAdmin',
    component: SecurityAdminComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: SecurityAdminFilterComponent
      }
    ]
  }
];

@NgModule({
  imports: [RouterModule.forChild(Routes)],
  exports: [RouterModule]
})
export class SecurityAdminRoutingModule {}
