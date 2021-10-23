import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { CanDeactivateGuard } from '../../../../guards/can-deactivate.guard';




const Routes: Routes = [
  {
    path: 'policy',
    // component: PolicyComponent,
    canActivate: [AuthGuard],
    children: [
              {
                path: '', pathMatch: 'full',
                // component: PolicyGridComponent 
              },
              {
                path: ':id',
                // component: PolicyDetailContainerComponent,
                canActivateChild: [AuthGuard],
                children: [
                                  {
                                    path: '', pathMatch: 'full',
                                    // component: PolicyDetailComponent,
                                    canDeactivate: [CanDeactivateGuard]
                                  },
                                  {
                                    path: 'log',
                                    // component: SetupLogComponent
                                  }

                        ]   
              }
    ]
  }
];




@NgModule({
  imports: [RouterModule.forChild(Routes)],
  exports: [RouterModule]
})
export class PolicyRoutingModule { }
