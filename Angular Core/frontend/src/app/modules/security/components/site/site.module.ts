import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DevExtremeModule } from 'devextreme-angular';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { SiteComponent } from './site/site.component';
import { SiteDetailComponent } from './site-detail/site-detail.component';
import { SiteDetailContainerComponent } from './site-detail-container/site-detail-container.component';
import { SiteGridComponent } from './site-grid/site-grid.component';
import { SiteRoutingModule } from './site-routing.module';
import { CorrCommonModule } from 'app/modules/common/common.module';
import { SiteLookupComponent } from './site-lookup/site-lookup.component';
import { MatControlsModule } from 'app/ngModules/mat-controls/mat-controls.module';

@NgModule({
  declarations: [
    SiteComponent,
    SiteDetailComponent,
    SiteDetailContainerComponent,
    SiteGridComponent,
    SiteLookupComponent
  ],
  entryComponents: [SiteLookupComponent],
  imports: [
    /**** Angular ******/
    CommonModule,
    FormsModule,
    ReactiveFormsModule,
    /**** Third Party Controls ******/
    DevExtremeModule,
    MatControlsModule,

    /**** CorrTec ******/
    CorrCommonModule,
    SiteRoutingModule
  ],

  exports: [
    SiteComponent,
    SiteDetailComponent,
    SiteDetailContainerComponent,
    SiteGridComponent
  ]
})
export class SiteModule {}
