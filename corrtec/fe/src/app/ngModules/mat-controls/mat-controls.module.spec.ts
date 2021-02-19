import { MatControlsModule } from './mat-controls.module';

describe('MatControlsModule', () => {
  let matControlsModule: MatControlsModule;

  beforeEach(() => {
    matControlsModule = new MatControlsModule();
  });

  it('should create an instance', () => {
    expect(matControlsModule).toBeTruthy();
  });
});
