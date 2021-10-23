import { IBreadcrumb } from "./breadcrumbs.model";
import { Subject, Observable } from "rxjs";
// import { Observable, Subject } from "app/ngModules/ng6-breadcrumbs/lib/node_modules/rxjs";
export declare class BreadcrumbsService {
    private breadcrumbs;
    private prefixedBreadcrumbs;
    breadcrumbsSource: Subject<IBreadcrumb[]>;
    breadcrumbsChanged$: Observable<IBreadcrumb[]>;
    constructor();
    store(breadcrumbs: IBreadcrumb[]): void;
    storePrefixed(breadcrumb: IBreadcrumb): void;
    get(): Observable<IBreadcrumb[]>;
    private storeIfUnique(newBreadcrumb);
}
