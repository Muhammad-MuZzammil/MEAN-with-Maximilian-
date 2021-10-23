import { Type } from '@angular/core';

export class ComponentItem {
  constructor(public componentId: string, public component: Type<any>, public data: any) {}
}
