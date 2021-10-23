import {
  Component,
  enableProdMode,
  Input,
  Renderer2,
  ElementRef,
  forwardRef,
  OnChanges,
  OnInit,
  Output,
  EventEmitter
} from '@angular/core';
import {
  ControlValueAccessor,
  NG_VALUE_ACCESSOR,
  NG_VALIDATORS,
  FormControl
} from '@angular/forms';

if (!/localhost/.test(document.location.host)) {
  enableProdMode();
}

@Component({
  selector: 'corr-input',
  templateUrl: './corrInput.component.html',
  providers: [
    {
      provide: NG_VALUE_ACCESSOR,
      useExisting: forwardRef(() => CorrInputComponent),
      multi: true
    },
    {
      provide: NG_VALIDATORS,
      useValue: forwardRef(() => CorrInputComponent),
      multi: true
    }
  ]
})
export class CorrInputComponent
  implements ControlValueAccessor, OnInit, OnChanges {
  /************ DX Input Props ***********/
  @Input() value = '';
  @Output() valueChange = new EventEmitter();

  @Input() id;
  @Input() name = this.id;
  @Input() mode = 'text';
  @Input() placeholder = 'Enter a value';
  @Input() showClearButton = false;
  @Input() disabled = '';
  @Input() isValid = true;
  @Input() maxLength = null;
  @Input() readOnly = '';
  @Input() tabIndex = 0;
  @Input() validationError = {};
  @Input() validationMessageMode = '';
  @Input() visible = true;
  @Input() width = '100%';

  /************ Corr Input Props ***********/
  @Input() textMode = 'ALPHANUM';
  @Input() onChange = '';

  /************ Patters ***********/
  password = '';
  maxDate: Date = new Date();
  alphaPattern: any = /^[A-Za-z]+$/;
  nonDigitPattern: any = /^[^0-9]+$/;
  phonePattern: any = /^\+\s*1\s*\(\s*[02-9]\d{2}\)\s*\d{3}\s*-\s*\d{4}$/;
  phoneRules: any = {
    X: /[02-9]/
  };

  validateTextModeFn: any = () => {};
  propagateChange: any = () => {};

  constructor(private _renderer: Renderer2, private _elementRef: ElementRef) {}

  ngOnInit = () => {
    // this.onChangeFunctions = this.onChangeFunctions + this.onChange;
  };

  ngOnChanges(changes) {
    if (changes.value !== undefined) {
      this.validateTextModeFn = createTextModeValidator(100, 0);
      this.propagateChange(this);
    }
  }

  onChangeFunctions(e) {
    // this.validateValue(e);
    this.valueChange.emit(e.value);
  }

  validateValue(e) {
    switch (this.textMode) {
      case 'ALPHA':
        if (!e.value.match(this.alphaPattern)) {
          this.validationError = { message: 'Field cannot be empty' };
          this.isValid = false;
          return;
        }

        break;

      case 'ALPHANUM':
        if (e.value.match('')) {
        }

        break;
    }

    this.validationError = { message: '' };
    this.isValid = true;
    return;
  }

  onFocusOutFunctions(e) {
    // this.valueChange.emit(e.value);
  }

  onKeyPressFunctions(e) {
    // this.valueChange.emit(e.value);
  }

  onPasteFunctions(e) {
    this.valueChange.emit(e.value);
  }

  writeValue(value: any) {
    if (value !== undefined) {
      this.value = value;
    }
  }

  registerOnChange(fn) {
    this.propagateChange = fn;
  }

  setDisabledState(isDisabled: boolean): void {
    // this._renderer.setProperty(this._elementRef.nativeElement, 'disabled', isDisabled);
    if (isDisabled) {
      this.disabled = 'disabled';
    } else {
      this.disabled = '';
    }
  }

  registerOnTouched() {}

  validate(c: FormControl) {
    alert('validate in Ctrl');
    return this.validateTextModeFn(c);
  }
}

export function createTextModeValidator(maxValue, minValue) {
  return (ctrl: FormControl) => {
    let err = {};
    switch (this.TextMode.toUpperCase()) {
      case 'ALPHA': {
        err = null;
        ctrl.value.forEach(char => {
          if (
            !(
              char.toLowerCase().charCodeAt(0) >= 97 &&
              char.toLowerCase().charCodeAt(0) <= 122
            )
          ) {
            this.value = ctrl.value.substring(ctrl.value.length() - 1);
          }
        });

        break;
      }
      case 'ALPHANUM': {
        // Check control's valye should be ALPHAbats + NUMbers only.
        break;
      }
      default: {
        break;
      }
    }

    return;
  };
}
/*
accessKey= null
                activeStateEnabled= false
                focusStateEnabled= true
                height= undefined
                hint= undefined
                hoverStateEnabled= true
                (onContentReady)= null
                (onCopy)= null
                (onCut)= null
                (onDisposing)= null
                (onEnterKey)= null
                (onFocusIn)= null
                (onInitialized)= null
                (onInput)= null
                (onOptionChanged)= null
                (onValueChanged)= null
                rtlEnabled= false
                showMaskMode= "always"
                spellcheck= false
                useMaskedValue= false
                width= undefined
*/
