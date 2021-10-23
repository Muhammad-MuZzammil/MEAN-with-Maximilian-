import { Injectable } from '@angular/core';

@Injectable()
export class ValidationComponent {

    constructor() {}

    
    ValidateInput = (event) => {
        alert('ValidateInput Method Called...!!!');
    }

    
    FormatNumber = (event) => {
        alert('FormatNumber Method Called...!!!');
    }
}
