import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';
import { LookupComponent } from 'app/modules/common/components/CoreScripts/lookup.component';
import { CommentDTO } from '../comment';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { FormBuilder } from '@angular/forms';
import { DataService } from 'app/appstore/data.service';

@Component({
  selector: 'corr-insert-comment-popup',
  templateUrl: './insert-comment-popup.component.html',
  styleUrls: ['./insert-comment-popup.component.scss']
})
export class InsertCommentPopupComponent extends LookupComponent<CommentDTO>
  implements OnInit {
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    private formBuilder: FormBuilder,
    public route: ActivatedRoute,
    public dataService: DataService
  ) {
    super(
      store,
      commonActions,
      componentFactoryResolver,
      router,
      route,
      'Insert Comments'
    );
    this.dynamicLookupVisible = true;
  }

  ngOnInit() {}

  // closePopup() {
  //   super.closePopup();

  // }
}
