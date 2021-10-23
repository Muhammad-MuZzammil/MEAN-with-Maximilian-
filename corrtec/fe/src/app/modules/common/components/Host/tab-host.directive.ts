import { Directive, ViewContainerRef } from '@angular/core';

@Directive({
  selector: '[corrTabHost]',
})

export class TabHostDirective {
  constructor(public viewContainerRef: ViewContainerRef) { }
}
