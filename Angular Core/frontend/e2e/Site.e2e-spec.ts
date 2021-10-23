import { browser, $$, by, element } from 'protractor';

describe('Protractor SITE', function() {
  it('should click the SETUP - Security - SITE', async () => {
    element(by.css('[data-item-id="1"] > div:nth-of-type(2)')).click();
    browser.sleep(500);
    element(by.css('[data-item-id="6"] [aria-selected]')).click();
    browser.sleep(1000);
    const header = element(by.css('.corrBreadcrumb'));
    expect(header.getText()).toBe('Setup / Security / Site');
  });

  it('SITE: Should click on Enter New icon, Save and Verify action', async () => {
    element(
      by.css(
        '.dx-toolbar-after .dx-toolbar-button:nth-of-type(2) .dx-button-content'
      )
    ).click();
    browser.sleep(1000);

    element(
      by.css(
        'form [class="col-xs-12 col-sm-6 col-md-3"]:nth-of-type(5) .dx-dropdowneditor-icon'
      )
    ).click();
    element(
      by.css(
        '.dx-scrollview-content [role="option"]:nth-of-type(1) .dx-list-item-content'
      )
    ).click();

    element(by.css('[isvalid]')).sendKeys('Bologna');
    element(
      by.css(
        'form > div:nth-of-type(2) [class="col-xs-12 col-sm-6 col-md-6"] [onchange]'
      )
    ).sendKeys('Bologna');
    element(
      by.css(
        'form > div:nth-of-type(2) [class="col-xs-12 col-sm-6 col-md-3"]:nth-of-type(16) [onchange]'
      )
    ).sendKeys('Bologna');
    element(
      by.css('[class="col-xs-12 col-sm-6 col-md-9"] [onchange]')
    ).sendKeys('Italy');

    element(
      by.css(
        '[class="col-xs-12 col-sm-6 col-md-3"]:nth-of-type(22) .dx-button-content'
      )
    ).click();
    browser.sleep(1000);
    element(by.css('.dx-datagrid-search-panel .dx-texteditor-input')).sendKeys(
      'ITALY'
    );
    browser.sleep(1000);
    element(by.css('[aria-describedby] .dx-template-wrapper div')).click();
    browser.sleep(1000);

    element(
      by.css(
        'form [class="col-xs-12 col-sm-6 col-md-3"]:nth-of-type(30) .dx-button-content'
      )
    ).click();
    browser.sleep(1000);
    element(by.css('input[role="textbox"]')).sendKeys('ATL');
    browser.sleep(1000);
    element(by.css('[aria-describedby] .dx-template-wrapper div')).click();
    browser.sleep(1000);

    element(by.css('form div:nth-of-type(4) .dx-button-content')).click();
    browser.sleep(1000);
    element(by.css('input[role="textbox"]')).sendKeys('Scotia');
    browser.sleep(1000);
    element(by.css('[aria-describedby] .dx-template-wrapper div')).click();
    browser.sleep(1000);

    element(by.css('[form]')).click();
    browser.sleep(1500);
    expect($$('[formcontrolname="statusDescr"]').getAttribute('value')).toEqual(
      ['ENTERED']
    );
    browser.sleep(1000);

    element(by.css('[placeholder] [aria-haspopup]')).click();
    browser.sleep(1000);
    $$(
      '.dx-scrollview-content [role="option"]:nth-of-type(4) .dx-list-item-content'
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
