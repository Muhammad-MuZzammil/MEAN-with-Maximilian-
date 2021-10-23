import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { TrxPbComponent } from './trx/trx.component';
import { TransactionAllDetailComponent } from './transaction-all-detail/transaction-all-detail.component';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';

const Routes: Routes = [
  {
    path: 'trx',
    component: TrxPbComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: 'transcationAllDetail',
        pathMatch: 'full',
        component: TransactionAllDetailComponent
      }
    ]
  }
];

@NgModule({
  imports: [RouterModule.forChild(Routes)],
  exports: [RouterModule]
})
export class TrxPbRoutingModule {}
