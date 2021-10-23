import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DevExtremeModule } from 'devextreme-angular';
import { CorrCommonModule } from '../common/common.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { GlobalSearchRoutingModule } from './global-search-routing.module';
import { GlobalSearchComponent } from './global-search/global-search.component';
import { GlobalSearhDetailGridComponent } from './global-searh-detail-grid/global-searh-detail-grid.component';
import { CorrSetupModule } from '../setup/setup.module';
import { GlobalSearchGridComponent } from './global-search-grid/global-search-grid.component';

@NgModule({
  declarations: [
    GlobalSearchComponent,
    GlobalSearhDetailGridComponent,
    GlobalSearchGridComponent
  ],
  imports: [
    /**** Angular ******/
    CommonModule,
    CorrCommonModule,
    FormsModule,
    ReactiveFormsModule,

    /**** Third Party Controls ******/
    DevExtremeModule,

    /**** CorrTec ******/

    GlobalSearchRoutingModule,
    CorrSetupModule
  ],
  exports: [GlobalSearchComponent, GlobalSearhDetailGridComponent]
})
export class CorrGlobalSearchModule {}
