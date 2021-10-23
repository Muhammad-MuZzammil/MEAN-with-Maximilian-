// import {CustomerLimitComponent} from './../../Components/Limit/Customer/customers/customers.component';

import { NgModule } from '@angular/core';
import { CommonModule, DecimalPipe } from '@angular/common';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { MatIconModule } from '@angular/material/icon';
import { RouterModule } from '@angular/router';

import {
  DxPopupModule,
  DxDataGridModule,
  DxTemplateModule,
  DxBulletModule,
  DxFormModule,
  DxButtonModule,
  DxTextBoxModule,
  DxTabPanelModule,
  DxTreeViewModule,
  DxValidatorModule,
  DxValidationSummaryModule,
  DxMenuModule,
  DxRadioGroupModule,
  DxTextAreaModule,
  DxSelectBoxModule,
  DxCheckBoxModule
} from 'devextreme-angular';

import { DevExtremeModule } from '../../ngModules/devextreme/devextreme.module';
import { MatControlsModule } from '../../ngModules/mat-controls/mat-controls.module';

import { CurrencyDirectiveFunctions } from './directives/currency-directive-functions';
import { CurrencyDirective } from './directives/currency-directive.directive';
import { CustomDateFormatService } from './directives/custom-date-format.service';
import { CbLimitparentComponent } from './components/CoreScripts/cb-limitparent.component';
import { CoreContainerComponent } from './components/CoreScripts/core-container.component';
import { CoreComponent } from './components/CoreScripts/core.component';
import { DetailComponent } from './components/CoreScripts/detail.component';
import { DynamicComponentLoadingComponent } from './components/CoreScripts/dynamicComponentLoading';
import { GridComponent } from './components/CoreScripts/grid.component';
import { ListComponent } from './components/CoreScripts/list.component';
import { FormAndListComponent } from './components/CoreScripts/listAndForm';
import { LookupComponent } from './components/CoreScripts/lookup.component';
import { SimpleComponent } from './components/CoreScripts/simple.component';
import { DetailContainerHostDirective } from './components/Host/detail-container-host.directive';
import { LookupHostDirective } from './components/Host/lookup-host.directive';
import { TabHostDirective } from './components/Host/tab-host.directive';
import { DynamicLookupComponent } from './components/Lookups/dynamic-lookup.component';
import { CorrInputComponent } from './components/CustomControls/CorrInput/corrInput.component';
import { DetailNavigationComponent } from './components/CustomControls/detail-navigation/detail-navigation.component';
import { FileUploadComponent } from './components/CustomControls/file-upload/file-upload.component';
import { FooterComponent } from './components/CustomControls/footer/footer.component';
import { HeaderComponent } from './components/CustomControls/header/header.component';
import { TimerComponent } from './components/CustomControls/timer/timer.component';
import { MenuComponent } from './components/Menu/menu/menu.component';
import { CurrencyDirectivePipe } from './directives/curency-directive';
import { AccordianComponent } from './components/accordian/accordian.component';
import { AccordianItemComponent } from './components/accordian-item/accordian-item.component';
import { CoreDynamicLookupGridDataComponentComponent } from './components/CoreScripts/core-dynamic-lookup-grid-data-component.component';
import { CoreMISComponent } from './components/CoreScripts/core-mis.component';
@NgModule({
  declarations: [
    CoreComponent,
    CoreContainerComponent,
    DynamicLookupComponent,
    GridComponent,
    CurrencyDirective,
    CurrencyDirectivePipe,
    DetailComponent,
    TabHostDirective,
    LookupHostDirective,
    DetailContainerHostDirective,
    CorrInputComponent,
    DetailNavigationComponent,
    MenuComponent,
    ListComponent,
    LookupComponent,
    SimpleComponent,
    HeaderComponent,
    FooterComponent,
    TimerComponent,
    CbLimitparentComponent,
    FormAndListComponent,
    FileUploadComponent,
    DynamicComponentLoadingComponent,
    AccordianComponent,
    AccordianItemComponent,
    CoreDynamicLookupGridDataComponentComponent,
    CoreMISComponent
  ],
  exports: [
    CoreComponent,
    CoreContainerComponent,
    DynamicLookupComponent,
    GridComponent,

    CurrencyDirective,
    CurrencyDirectivePipe,
    DetailComponent,
    TabHostDirective,
    LookupHostDirective,
    DetailContainerHostDirective,
    DetailNavigationComponent,
    CorrInputComponent,
    MenuComponent,
    HeaderComponent,
    FooterComponent,
    TimerComponent,
    FormAndListComponent,
    AccordianComponent,
    AccordianItemComponent
  ],
  entryComponents: [DynamicLookupComponent],
  imports: [
    CommonModule,
    FormsModule,
    ReactiveFormsModule,
    RouterModule,
    // BreadcrumbsModule,
    DxRadioGroupModule,
    DxCheckBoxModule,
    // DxPopupModule,
    // DxDataGridModule,
    //    DxTemplateModule,
    //    DxBulletModule,
    //    DxFormModule,
    //    DxButtonModule,
    //    DxTextBoxModule,
    //    DxTabPanelModule,
    //     DxTreeViewModule,
    //     DxValidatorModule,
    //     DxMenuModule,
    //    DxValidationSummaryModule
    DxSelectBoxModule,

    /**** Third Party Controls ******/
    DevExtremeModule,
    DxTextAreaModule,
    MatControlsModule
  ],
  providers: [DecimalPipe, CurrencyDirectiveFunctions, CustomDateFormatService]
})
export class CorrCommonModule {}
