import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { PermanentMisComponent } from './permanent-mis/permanent-mis.component';
import { CustomerLimitsComponent } from './customer-limits/customer-limits.component';

// const Routes: Routes = [
//   {
//     path: 'permanentlimit',
//     component: PermanentMisComponent,
//     canActivate: [AuthGuard],
//     children: [
//       {
//         path: 'customerlimit',
//         pathMatch: 'full',
//         component: CustomerLimitsComponent
//       }
//     ]
//   }
// ];

@NgModule({
  //   imports: [RouterModule.forChild(Routes)],
  exports: [RouterModule]
})
export class PermanentLimitsRoutingModule {}
