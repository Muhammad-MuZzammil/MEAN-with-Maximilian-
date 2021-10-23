import { browser, $$, by, element } from 'protractor';

describe('Protractor Collateral', function() {
  it('COLLATERAL: should click the SETUP - Admin - Collateral menu', async () => {
    // browser.waitForAngularEnabled(false);

    browser
      .actions()
      .doubleClick(element(by.id('mnu2')))
      .perform();
    browser.sleep(1000);

    browser
      .actions()
      .doubleClick(element(by.id('mnu7')))
      .perform();
    browser.sleep(1000);

    browser
      .actions()
      .doubleClick(element(by.id('mnu12')))
      .perform();
    browser.sleep(1000);

    const header = element(by.css('.corrBreadcrumb'));
    expect(header.getText()).toBe('Setup / Admin / Collateral');
  });

  it('COLLATERAL: Should click on Enter New icon, Save and Verify action', async () => {
    element(
      by.css('.dx-toolbar-after .dx-toolbar-button:nth-of-type(2) [role]')
    ).click();
    element(by.css('[formcontrolname="colCode"]')).sendKeys('Gold');
    element(by.css('[formcontrolname="colName"]')).sendKeys('Gold Collateral');
    element(by.css('[formcontrolname="colInterfaceCode"]')).sendKeys('GLD');
    element(
      by.css('[formcontrolname="colPercentColAmtToReduceFromTrans"]')
    ).sendKeys('60');
    element(by.id('chkColReduceFromTransAmount')).click();

    element(by.id('btnSave')).click();
    browser.sleep(1500);

    expect(
      $$('[formcontrolname="statusDescr"]').getAttribute('value')
    ).toEqual(['Entered']);
    browser.sleep(1000);

    element(by.id('ActionSelection')).click();
    element(
      by.css(
        '.dx-scrollview-content [role="option"]:nth-of-type(6) .dx-list-item-content'
      )
    ).click();
    browser.sleep(1000);
    expect(
      $$('[formcontrolname="statusDescr"]').getAttribute('value')
    ).toEqual(['Verified']);
    browser.sleep(1000);
  });

  it('COLLATERAL: Should perform Update and Verify action', async () => {
    element(by.css('[aria-haspopup]')).click();
    browser.sleep(2000);
    element(
      by.css('div:nth-of-type(1) > .dx-item-content.dx-list-item-content')
    ).click();
    browser.sleep(1000);
    element(by.css('input[role="textbox"]')).sendKeys('Gold');
    browser.sleep(1000);
    element(by.css('td:nth-of-type(1) .dx-datagrid-search-text')).click();
    browser.sleep(1000);

    element(by.css('[formcontrolname="colName"]')).clear();
    element(by.css('[formcontrolname="colName"]')).sendKeys(
      'Gold Collateral 1'
    );
    browser.sleep(1000);

    element(by.id('ActionSelection')).click();
    browser.sleep(2000);
    element(
      by.css(
        '.dx-scrollview-content [role="option"]:nth-of-type(5) .dx-list-item-content'
      )
    ).click();
    browser.sleep(1000);
    expect(
      $$('[formcontrolname="statusDescr"]').getAttribute('value')
    ).toEqual(['Modified']);
    browser.sleep(1000);

    var Actioncombo = element(by.id('ActionSelection'));
    browser.sleep(2000);
    Actioncombo.click();

    element(
      by.css(
        '.dx-scrollview-content [role="option"]:nth-of-type(5) .dx-list-item-content'
      )
    ).click();
    browser.sleep(1000);
    expect(
      $$('[formcontrolname="statusDescr"]').getAttribute('value')
    ).toEqual(['Verified']);
    browser.sleep(1000);
  });

  it('should click on Logout and then Re-login', async () => {
    browser.sleep(3000);
    element(by.css('[title="Logout"]')).click();
    browser.sleep(1000);
    element(by.css('.button')).click();
    browser.sleep(1000);
    const header = element(by.css('.col-md-8.col-sm-7.col-xs-9'));
    expect(header.getText()).toBe(
      'Global Counter Party & Country Limits Management'
    );
    browser.sleep(3000);
  });
});
