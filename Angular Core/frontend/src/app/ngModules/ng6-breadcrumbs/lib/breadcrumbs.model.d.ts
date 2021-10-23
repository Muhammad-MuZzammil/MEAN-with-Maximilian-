import { Params } from "@angular/router";

// import { Params } from "app/ngModules/ng6-breadcrumbs/lib/node_modules/@angular/router";
export interface IBreadcrumb {
    label: string;
    params: Params;
    url: string;
}
