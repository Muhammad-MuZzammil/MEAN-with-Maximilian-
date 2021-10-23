import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { ProcessComponent } from './process/process.component';
import { AuthGuard } from 'app/guards/auth.guard';
import { RunningprocessGridComponent } from './runningprocess-grid/runningprocess-grid.component';
import { ManualprocessGridComponent } from './manualprocess-grid/manualprocess-grid.component';

const routes: Routes = [
  {
    path: 'runningprocess',
    component: ProcessComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: RunningprocessGridComponent
      }
    ]
  },
  {
    path: 'manualprocess',
    component: ProcessComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: ManualprocessGridComponent
      }
    ]
  }
];

@NgModule({
  imports: [RouterModule.forChild(routes)],
  exports: [RouterModule]
})
export class ProcressRoutingModule {}
