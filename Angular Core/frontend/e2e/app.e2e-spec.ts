import { CorrRiskUIPage } from './app.po';
import { browser, $$, by, element } from 'protractor';

describe('CorrRisk UI App', () => {
  let page: CorrRiskUIPage;
  // browser.ignoreSynchronization = true;
  browser
    .manage()
    .window()
    .maximize();
  // browser
  //   .manage()
  //   .window()
  //   .setSize(1600, 700);

  beforeEach(() => {
    page = new CorrRiskUIPage();
  });

  it('should display Login Page header', done => {
    page.navigateTo();
    page
      .getParagraphText()
      .then(msg => expect(msg).toEqual('Login'))
      .then(done, done.fail);
  });
  it('should check the page title', function() {
    expect(browser.getTitle()).toEqual('CorrRisk');
  });
  it('should check the Login page header', function() {
    const header = element(by.css('h2'));
    expect(header.getText()).toBe('Login');
  });
  it('should Login into CorrRisk', async () => {
    $$('[formcontrolname="username"]').clear();
    $$('[formcontrolname="username"]').sendKeys('KASHIF');
    $$('[formcontrolname="password"]').clear();
    $$('[formcontrolname="password"]').sendKeys('1');
    $$('.button').click();
    browser.sleep(1000);
    browser.waitForAngularEnabled(false);
    const header = element(by.css('.col-md-8.col-sm-7.col-xs-9'));
    expect(header.getText()).toBe(
      'Global Counter Party & Country Limits Management'
    );
    browser.sleep(3000);
  });
});
