import { browser, $$, by, element } from 'protractor';

describe('Protractor Fee Type', function() {
  it('should click the SETUP - Type - Fee Type menu', async () => {
    element(by.css('[data-item-id="2"] > div:nth-of-type(2)')).click();
    browser.sleep(500);
    element(by.css('[data-item-id="22"] > div:nth-of-type(2)')).click();
    browser.sleep(1000);
    browser
      .actions()
      .mouseMove(
        element(by.css('[data-item-id="29"] .dx-treeview-item-content'))
      )
      .click()
      .perform();
    browser.sleep(1000);
    const header = element(by.css('.corrBreadcrumb'));
    expect(header.getText()).toBe('Setup / Type / Fee Type');
  });

  it('Fee Type: Should click on Enter New icon, Save and Verify action', async () => {
    element(
      by.css(
        '.dx-toolbar-after .dx-toolbar-button:nth-of-type(2) .dx-button-content'
      )
    ).click();
    browser.sleep(1000);

    element(by.css('input#txtCode')).sendKeys('DOC');
    element(by.css('[formcontrolname="riskFeeTypeName"]')).sendKeys(
      'Documentation'
    );
    element(by.css('input#txtinterfaceCode')).sendKeys('12');

    element(
      by.css(
        '#divSubTab0 [class="col-xs-12 col-sm-6 col-md-3"]:nth-of-type(15) [aria-haspopup]'
      )
    ).click();
    browser.sleep(1000);
    element(
      by.css('div[role="option"] > .dx-item-content.dx-list-item-content')
    ).click();

    element(
      by.css(
        '#divSubTab0 [class="col-xs-12 col-sm-6 col-md-3"]:nth-of-type(18) [aria-haspopup]'
      )
    ).click();
    browser.sleep(1000);
    element(
      by.css('[data-bind] [role="option"]:nth-of-type(1) .dx-list-item-content')
    ).click();

    element(by.css('input#txtisAllInTypeFee')).click();
    element(by.css('input#txtisInterestFee')).click();
    element(by.css('input#txtisApplyBPSSpread')).click();

    element(by.css('dx-button[role="button"] > .dx-button-content')).click();
    browser.sleep(1000);
    element(by.css('input[role="textbox"]')).clear();
    element(by.css('input[role="textbox"]')).sendKeys('EURO');
    browser.sleep(1000);
    element(by.css('[aria-describedby] .dx-template-wrapper div')).click();

    element(by.css('[formcontrolname="minBps"]')).sendKeys('50');
    element(by.css('[formcontrolname="maxBps"]')).sendKeys('500');
    element(by.css('[formcontrolname="aimAchieveBps"]')).sendKeys('250');

    element(by.css('[formcontrolname="minDolarAmount"]')).sendKeys('500');
    element(by.css('[formcontrolname="maxFeeAmount"]')).sendKeys('50000');
    element(by.css('[formcontrolname="aimAchieveAmount"]')).sendKeys('5000');

    element(
      by.css(
        '#divSubTab0 [class="col-xs-8 col-sm-3 col-md-2"]:nth-of-type(42) [aria-haspopup]'
      )
    ).click();
    browser.sleep(500);
    element(
      by.css('[data-bind] [role="option"]:nth-of-type(1) .dx-list-item-content')
    ).click();
    browser.sleep(500);

    element(
      by.css(
        '#divSubTab0 [class="col-xs-8 col-sm-3 col-md-2"]:nth-of-type(44) [aria-haspopup]'
      )
    ).click();
    browser.sleep(500);
    element(
      by.css('[data-bind] [role="option"]:nth-of-type(1) .dx-list-item-content')
    ).click();
    browser.sleep(500);

    element(
      by.css(
        '#divSubTab0 [class="col-xs-8 col-sm-3 col-md-2"]:nth-of-type(46) [aria-haspopup]'
      )
    ).click();
    browser.sleep(500);
    element(by.css('[data-bind] .dx-list-item-content')).click();
    browser.sleep(500);

    element(
      by.css(
        '#divSubTab0 [class="col-xs-8 col-sm-3 col-md-2"]:nth-of-type(48) [aria-haspopup]'
      )
    ).click();
    browser.sleep(500);
    element(
      by.css('[data-bind] [role="option"]:nth-of-type(1) .dx-list-item-content')
    ).click();
    browser.sleep(500);

    element(
      by.css(
        '#divSubTab0 [class="col-xs-8 col-sm-3 col-md-2"]:nth-of-type(50) [aria-haspopup]'
      )
    ).click();
    browser.sleep(500);
    element(
      by.css('[data-bind] [role="option"]:nth-of-type(1) .dx-list-item-content')
    ).click();
    browser.sleep(500);

    element(
      by.css(
        '#divSubTab0 [class="col-xs-8 col-sm-3 col-md-2"]:nth-of-type(52) [aria-haspopup]'
      )
    ).click();
    browser.sleep(500);
    element(
      by.css('[data-bind] [role="option"]:nth-of-type(1) .dx-list-item-content')
    ).click();
    browser.sleep(500);

    element(by.css('input#txtisAllowSharing')).click();
    element(by.css('input#txtisFeeStartB4DealDate')).click();
    browser.sleep(1000);

    element(by.css('[form]')).click();
    browser.sleep(1500);
    expect($$('[formcontrolname="statusDescr"]').getAttribute('value')).toEqual(
      ['ENTERED']
    );
    browser.sleep(1000);

    // element(by.css('#ActionSelection [aria-haspopup]')).click();
    // browser.sleep(1000);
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
