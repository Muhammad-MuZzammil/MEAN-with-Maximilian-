import { Directive, ViewContainerRef } from '@angular/core';

@Directive({
  selector: '[corrDetailContainerHost]',
})

export class DetailContainerHostDirective {
  constructor(public viewContainerRef: ViewContainerRef) { }
}
