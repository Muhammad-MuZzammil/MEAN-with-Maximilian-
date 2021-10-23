import { DevextremeModule } from './devextreme.module';

describe('DevextremeModule', () => {
  let devextremeModule: DevextremeModule;

  beforeEach(() => {
    devextremeModule = new DevextremeModule();
  });

  it('should create an instance', () => {
    expect(devextremeModule).toBeTruthy();
  });
});
