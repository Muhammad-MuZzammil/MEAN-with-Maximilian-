import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from '../../../common/common.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { UCRComponent } from './ucr/ucr.component';
import { UCRGridComponent } from './ucr-grid/ucr-grid.component';
import { UCRDetailComponent } from './ucr-detail/ucr-detail.component';
import { UCRDetailContainerComponent } from './ucr-detail-container/ucr-detail-container.component';
import { UCRRoutingModule } from './ucr-routing.module';
import { UcrLookupComponent } from './ucr-lookup/ucr-lookup.component';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';
import { MatIconModule } from '@angular/material/icon';
import { UcrListComponent } from './ucr-list/ucr-list.component';
import { UcrLookupIGComponent } from './ucr-lookupIG/ucr-lookupIG.component';

@NgModule({
  declarations: [
    UCRComponent,
    UCRGridComponent,
    UCRDetailComponent,
    UCRDetailContainerComponent,
    UcrLookupIGComponent,
    UcrLookupComponent,
    UcrListComponent

    // UCRListComponent,
  ],
  entryComponents: [UcrLookupIGComponent, UcrLookupComponent],

  imports: [
    /**** Angular ******/
    CommonModule,
    FormsModule,
    ReactiveFormsModule,
    MatIconModule,

    /**** Third Party Controls ******/
    DevExtremeModule,
    MatControlsModule,

    /**** CorrTec ******/
    CorrCommonModule,
    UCRRoutingModule
  ],
  exports: [
    UCRComponent,
    UCRGridComponent,
    UCRDetailComponent,
    UCRDetailContainerComponent,
    // UCRListComponent,
    UcrLookupComponent,
    UcrLookupIGComponent
  ]
})
export class UCRModule {}
