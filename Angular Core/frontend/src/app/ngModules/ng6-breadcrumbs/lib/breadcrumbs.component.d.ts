// import { OnInit } from "app/ngModules/ng6-breadcrumbs/lib/node_modules/@angular/core";
// import { Router, ActivatedRoute, Params } from "app/ngModules/ng6-breadcrumbs/lib/node_modules/@angular/router";
import { IBreadcrumb } from "./breadcrumbs.model";
import { BreadcrumbsService } from "./breadcrumbs.service";
import { OnInit } from "@angular/core";
import { ActivatedRoute, Router, Params } from "@angular/router";

export declare class BreadcrumbComponent implements OnInit {
    private breadcrumbService;
    private activatedRoute;
    private router;
    private ROUTE_DATA_BREADCRUMB;
    private ROUTE_PARAM_BREADCRUMB;
    private PREFIX_BREADCRUMB;
    private currentBreadcrumbs;
    breadcrumbs: IBreadcrumb[];
    allowBootstrap: boolean;
    addClass: string;
    constructor(breadcrumbService: BreadcrumbsService, activatedRoute: ActivatedRoute, router: Router);
    hasParams(breadcrumb: IBreadcrumb): (string | Params)[];
    ngOnInit(): void;
    private generateBreadcrumbTrail();
}
