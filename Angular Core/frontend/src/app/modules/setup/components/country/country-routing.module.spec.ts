import { CountryRoutingModule } from './country-routing.module';

describe('CountryRoutingModule', () => {
  let countryRoutingModule: CountryRoutingModule;

  beforeEach(() => {
    countryRoutingModule = new CountryRoutingModule();
  });

  it('should create an instance', () => {
    expect(countryRoutingModule).toBeTruthy();
  });
});
