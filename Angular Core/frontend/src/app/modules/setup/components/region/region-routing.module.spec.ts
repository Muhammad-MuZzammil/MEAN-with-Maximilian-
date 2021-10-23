import { RegionRoutingModule } from './region-routing.module';

describe('RegionRoutingModule', () => {
  let regionRoutingModule: RegionRoutingModule;

  beforeEach(() => {
    regionRoutingModule = new RegionRoutingModule();
  });

  it('should create an instance', () => {
    expect(regionRoutingModule).toBeTruthy();
  });
});
