import { browser, $$, by, element } from 'protractor';

describe('Protractor Product', function() {
  it('should click the SETUP - ADMIN - Product menu', async () => {
    element(by.css('[data-item-id="2"] > div:nth-of-type(2)')).click();
    browser.sleep(500);
    element(by.css('[data-item-id="7"] > div:nth-of-type(2)')).click();
    browser.sleep(1000);
    browser
      .actions()
      .mouseMove(
        element(by.css('[data-item-id="28"] .dx-treeview-item-content'))
      )
      .click()
      .perform();
    browser.sleep(1000);
    const header = element(by.css('.corrBreadcrumb'));
    expect(header.getText()).toBe('Setup / Admin / Product');
  });

  it('Product: Should click on Enter New icon, Save and Verify action', async () => {
    element(
      by.css(
        '.dx-toolbar-after .dx-toolbar-button:nth-of-type(2) .dx-button-content'
      )
    ).click();
    browser.sleep(1000);

    element(by.css('input#txtCode')).sendKeys('LC');
    element(by.css('[formcontrolname="productName"]')).sendKeys(
      'Letter of Credit'
    );

    element(
      by.css(
        '[ng-reflect-form] [class="col-xs-12 col-sm-6 col-md-9"]:nth-of-type(11) [aria-haspopup]'
      )
    ).click();
    browser.sleep(1000);
    element(
      by.css(
        '.dx-scrollview-content [role="option"]:nth-of-type(1) .dx-list-item-content'
      )
    ).click();
    browser.sleep(1000);

    element(
      by.css(
        '[ng-reflect-form] [class="col-xs-12 col-sm-6 col-md-3"]:nth-of-type(13) [aria-haspopup]'
      )
    ).click();
    browser.sleep(1000);
    element(
      by.css('[data-bind] [role="option"]:nth-of-type(1) .dx-list-item-content')
    ).click();
    browser.sleep(1000);

    element(
      by.css(
        '[ng-reflect-form] [class="col-xs-12 col-sm-6 col-md-3"]:nth-of-type(18) .dx-button-content'
      )
    ).click();
    browser.sleep(1000);
    element(
      by.css('[role] [role="row"]:nth-of-type(1) .dx-template-wrapper div')
    ).click();
    browser.sleep(1000);

    element(by.css('input#txtisSilentGuExpDate')).click();

    element(
      by.css(
        '[ng-reflect-form] [class="col-xs-12 col-sm-6 col-md-3"]:nth-of-type(22) .dx-button-content'
      )
    ).click();
    browser.sleep(1000);
    element(by.css('input[role="textbox"]')).sendKeys('Letter');
    browser.sleep(1000);
    element(by.css('[aria-describedby] .dx-template-wrapper div')).click();
    browser.sleep(1000);
    element(by.css('input#txtisAsstCatgru')).click();

    browser.sleep(1000);
    element(by.css('[form]')).click();
    browser.sleep(1500);
    expect($$('[formcontrolname="statusDescr"]').getAttribute('value')).toEqual(
      ['ENTERED']
    );
    browser.sleep(1000);

    // element(by.css('[aria-haspopup]')).click();
    // browser.sleep(3000);
    // element(
    //   by.css(
    //     '.dx-scrollview-content [role="option"]:nth-of-type(4) .dx-list-item-content'

    //   )
    // ).click();
    // browser.sleep(1000);
    // expect($$('[formcontrolname="statusDescr"]').getAttribute('value')).toEqual(['VERIFIED']);
    // browser.sleep(1000);
  });

  it('should click on Logout and then Re-login', async () => {
    browser.sleep(1000);
    element(by.css('[title="Logout"]')).click();
    browser.sleep(1000);
    element(by.css('.button')).click();
    browser.sleep(1000);
    const header = element(by.css('[class="col-xs-9 col-sm-7 col-md-9"]'));
    expect(header.getText()).toBe('Administration Module');
    browser.sleep(3000);
  });
});
