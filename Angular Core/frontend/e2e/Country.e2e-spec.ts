import { browser, $$, by, element } from 'protractor';

describe('Protractor Country', function() {
  it('should click the SETUP - ADMIN - Country menu', async () => {
    element(by.css('[data-item-id="2"] > div:nth-of-type(2)')).click();
    browser.sleep(500);
    element(by.css('[data-item-id="7"] > div:nth-of-type(2)')).click();
    browser.sleep(1000);
    browser
      .actions()
      .mouseMove(
        element(by.css('[data-item-id="8"] .dx-treeview-item-content'))
      )
      .click()
      .perform();
    browser.sleep(1000);
    const header = element(by.css('.corrBreadcrumb'));
    expect(header.getText()).toBe('Setup / Admin / Country');
  });

  it('Country: Should click on Enter New icon, Save and Verify action', async () => {
    element(
      by.css(
        '.dx-toolbar-after .dx-toolbar-button:nth-of-type(2) .dx-button-content'
      )
    ).click();
    browser.sleep(1000);

    element(by.css('[formcontrolname="ctryCode"]')).sendKeys('FI');
    element(by.css('[formcontrolname="ctryName"]')).sendKeys('Finland');

    element(
      by.css(
        'form [class="col-xs-12 col-sm-6 col-md-3"]:nth-of-type(13) [type]'
      )
    ).click();

    element(
      by.css(
        'form [class="col-xs-12 col-sm-6 col-md-3"]:nth-of-type(15) .dx-dropdowneditor-icon'
      )
    ).click();
    browser.sleep(1000);
    browser
      .actions()
      .mouseMove(
        element(
          by.css(
            '.dx-scrollview-content [role="option"]:nth-of-type(36) .dx-list-item-content'
          )
        )
      )
      .click()
      .perform();

    element(
      by.css(
        '.dx-radiogroup-horizontal [role="radio"]:nth-of-type(1) .dx-radio-value-container'
      )
    ).click();

    element(
      by.css(
        '[class="col-xs-12 col-sm-6 col-md-3"]:nth-of-type(25) .dx-button-content'
      )
    ).click();
    browser.sleep(1000);
    element(
      by.css('[data-bind] [role="row"]:nth-of-type(1) .dx-template-wrapper div')
    ).click();
    browser.sleep(1000);

    element(by.css('[formcontrolname="srcScore"]')).sendKeys('6');
    element(by.css('[formcontrolname="rank"]')).sendKeys('12');
    browser.sleep(1000);
    browser
      .actions()
      .mouseMove(
        element(
          by.css(
            '[role="grid"] tbody > [role="row"]:nth-child(4) .dx-radiobutton-icon'
          )
        )
      )
      .click()
      .perform();
    browser.sleep(1000);

    element(by.css('[form]')).click();
    browser.sleep(1500);
    expect($$('[formcontrolname="statusDescr"]').getAttribute('value')).toEqual(
      ['ENTERED']
    );
    browser.sleep(1000);

    browser
      .actions()
      .mouseMove(
        element(by.css('[data-item-id="8"] .dx-treeview-item-content'))
      )
      .click()
      .perform();
    browser.sleep(1000);
    element(by.css('input[role="textbox"]')).sendKeys('Finland');
    browser.sleep(1000);
    element(by.css('td:nth-of-type(1) > div > div')).click();
    browser.sleep(1000);

    element(by.css('[aria-haspopup]')).click();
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

  it('Country: Should perform Update and Verify action', async () => {
    $$('[placeholder] [aria-haspopup]').click();
    browser.sleep(2000);
    element(
      by.css(
        '.dx-scrollview-content [role="option"]:nth-of-type(1) .dx-list-item-content'
      )
    ).click();
    browser.sleep(1000);
    element(by.css('input[role="textbox"]')).sendKeys('Finland');
    browser.sleep(1000);
    element(by.css('td:nth-of-type(1) > div > div')).click();
    browser.sleep(1000);

    element(by.css('[formcontrolname="ctryName"]')).clear();
    element(by.css('[formcontrolname="ctryName"]')).sendKeys('finland 1');
    browser.sleep(1000);

    element(by.css('[aria-haspopup]')).click();
    browser.sleep(2000);
    element(
      by.css(
        '.dx-scrollview-content [role="option"]:nth-of-type(4) .dx-list-item-content'
      )
    ).click();
    browser.sleep(1000);
    expect($$('[formcontrolname="statusDescr"]').getAttribute('value')).toEqual(
      ['MODIFIED']
    );
    browser.sleep(1000);

    element(by.css('[aria-haspopup]')).click();
    browser.sleep(2000);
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
