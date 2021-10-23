import { ClientTypeModule } from './client-type.module';

describe('CountryModule', () => {
  let clientTypeModule: ClientTypeModule;

  beforeEach(() => {
    clientTypeModule = new ClientTypeModule();
  });

  it('should create an instance', () => {
    expect(clientTypeModule).toBeTruthy();
  });
});
