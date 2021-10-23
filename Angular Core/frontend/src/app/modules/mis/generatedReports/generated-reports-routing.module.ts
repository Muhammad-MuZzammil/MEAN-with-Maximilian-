import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Routes, RouterModule } from '@angular/router';
import { UserGeneratedReportsContainerComponent } from './user-generated-reports-container/user-generated-reports-container.component';
import { AuthGuard } from 'app/guards/auth.guard';
import { UserGeneratedReportsComponent } from './user-generated-reports/user-generated-reports.component';

const Routes: Routes = [
  {
    path: 'generatedReports',
    component: UserGeneratedReportsContainerComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: UserGeneratedReportsComponent
      }
    ]
  }
];

@NgModule({
  imports: [RouterModule.forChild(Routes)],
  exports: [RouterModule]
})
export class GeneratedReportsRoutingModule {}
