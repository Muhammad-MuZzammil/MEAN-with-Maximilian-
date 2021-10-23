import { Directive, ViewContainerRef } from '@angular/core';

@Directive({
  selector: '[corrLookupHost]',
})

export class LookupHostDirective {
  constructor(public viewContainerRef: ViewContainerRef) { }
}
