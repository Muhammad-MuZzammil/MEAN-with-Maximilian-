import { ClientTypeRoutingModule } from './client-type-routing.module';

describe('ClientTypeRoutingModule', () => {
  let clienttypeRoutingModule: ClientTypeRoutingModule;

  beforeEach(() => {
    clienttypeRoutingModule = new ClientTypeRoutingModule();
  });

  it('should create an instance', () => {
    expect(clienttypeRoutingModule).toBeTruthy();
  });
});
