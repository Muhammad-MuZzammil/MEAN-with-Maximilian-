import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { ClientTypeDetailContainerComponent } from './client-type-detail-container.component';
import { DxTabPanelModule } from 'devextreme-angular';
import { appStoreProviders } from '../../../../../appstore/app.store';



describe('ClientTypeDetailContainerComponent', () => {
  let component: ClientTypeDetailContainerComponent;
  let fixture: ComponentFixture<ClientTypeDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ ClientTypeDetailContainerComponent ],
      imports:[DxTabPanelModule],
      providers:[appStoreProviders]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(ClientTypeDetailContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
