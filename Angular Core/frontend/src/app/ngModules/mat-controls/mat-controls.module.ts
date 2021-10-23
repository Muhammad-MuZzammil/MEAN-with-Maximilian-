import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';

import { MatInputModule } from '@angular/material/input';
import { MatButtonModule } from '@angular/material/button';
import { MatTabsModule } from '@angular/material/tabs';
import { MatIconModule } from '@angular/material/icon';
@NgModule({
  imports: [
    CommonModule,

    /******** Mat Controls**************/
    MatIconModule
    // MatInputModule,
    // MatButtonModule,
    // MatTabsModule
  ],
  exports: [
    /******** Mat Controls**************/
    MatIconModule
    // MatInputModule,
    // MatButtonModule,
    // MatTabsModule
  ],
  declarations: []
})
export class MatControlsModule {}
