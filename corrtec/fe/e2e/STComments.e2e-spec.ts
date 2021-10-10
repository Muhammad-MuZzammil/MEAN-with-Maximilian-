import { browser, $$, by, element } from 'protractor';

describe('Protractor Standard Comments', function() {
  it('should click the SETUP - ADMIN - Standard Comments menu', async () => {
    element(by.css('[data-item-id="2"] > div:nth-of-type(2)')).click();
    browser.sleep(500);
    element(by.css('[data-item-id="7"] > div:nth-of-type(2)')).click();
    browser.sleep(1000);
    browser
      .actions()
      .mouseMove(
        element(by.css('[data-item-id="26"] .dx-treeview-item-content'))
      )
      .click()
      .perform();
    browser.sleep(1000);
    const header = element(by.css('.corrBreadcrumb'));
    expect(header.getText()).toBe('Setup / Admin / Standard Comments');
  });

  it('Standard Comments: Should click on Enter New icon, Save and Verify action', async () => {
    element(
      by.css(
        '.dx-toolbar-after .dx-toolbar-button:nth-of-type(2) .dx-button-content'
      )
    ).click();
    browser.sleep(1000);

    element(by.css('[formcontrolname="standardCommentCode"]')).sendKeys('STND');
    element(by.css('[formcontrolname="standardCommentHeading"]')).sendKeys(
      'Standard Comments'
    );
    element(by.css('textarea[role="textbox"]')).sendKeys(
      'There must be a clear mention of the due date by when the beneficiary/exporter shall receive the payment from a bank issuing the LC.'
    );
    element(by.css('dx-button[role="button"] > .dx-button-content')).click();
    browser.sleep(1000);
    element(by.css('input[role="textbox"]')).sendKeys('TFCCCA');
    browser.sleep(1000);
    element(by.css('[aria-describedby] .dx-template-wrapper div')).click();
    browser.sleep(1000);

    element(by.css('[form]')).click();
    browser.sleep(1500);
    expect($$('[formcontrolname="statusDescr"]').getAttribute('value')).toEqual(
      ['ENTERED']
    );
    browser.sleep(1000);

    element(by.css('#ActionSelection [aria-haspopup]')).click();
    browser.sleep(1000);
    element(
      by.css(
        '.dx-scrollview-content [role="option"]:nth-of-type(4) .dx-list-item-content'
      )
    ).click();
    browser.sleep(1000);
    expect($$('[formcontrolname="statusDescr"]').getAttribute('value')).toEqual(
      ['VERIFIED']
    );
    browser.sleep(1000);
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
