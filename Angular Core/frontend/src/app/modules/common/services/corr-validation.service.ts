import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class CorrValidationService {

  constructor() { }

  ValidateInput = (event) => {
    alert('ValidateInput Method Called...!!!');
  }


  FormatNumber = (event) => {
      alert('FormatNumber Method Called...!!!');
  }
}
