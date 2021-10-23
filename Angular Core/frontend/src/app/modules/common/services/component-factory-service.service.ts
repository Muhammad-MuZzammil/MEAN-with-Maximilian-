import {
  ComponentFactoryResolver,
  Injectable,
  ComponentRef,
  ViewChild
} from '@angular/core';
import { LookupHostDirective } from '../components/Host/lookup-host.directive';

@Injectable({
  providedIn: 'root'
})
export class ComponentFactoryServiceService {
  @ViewChild(LookupHostDirective) lookupHost: LookupHostDirective;
  private componentRef: ComponentRef<any>;
  constructor(private componentFactoryResolver: ComponentFactoryResolver) {}

  createComponent(
    componentInstance: any,
    viewContainer: any
  ): ComponentRef<any> {
    // debugger;
    const componentFactory = this.componentFactoryResolver.resolveComponentFactory(
      componentInstance
    );
    const viewContainerRef = viewContainer.viewContainerRef;
    //   viewContainerRef.clear();
    this.componentRef = viewContainerRef.createComponent(componentFactory);
    return this.componentRef;
  }

  destroyComponent(viewContainer) {
    /// debugger;
    //commentRemoved(viewContainer.viewContainerRef);
    viewContainer.viewContainerRef.clear();
    if (this.componentRef || this.lookupHost) {
      //    debugger;
      this.componentRef.destroy();
    }
    //  debugger;
  }
}
