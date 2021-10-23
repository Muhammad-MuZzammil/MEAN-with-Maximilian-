import { browser, $$, by, element } from 'protractor';

describe('Protractor Counter Party', function() {
  it('should click the SETUP - ADMIN - Counter Party menu', async () => {
    element(by.css('[data-item-id="2"] > div:nth-of-type(2)')).click();
    browser.sleep(500);
    element(by.css('[data-item-id="7"] > div:nth-of-type(2)')).click();
    browser.sleep(1000);
    element(by.css('[data-item-id="35"] .dx-treeview-item-content')).click();
    browser.sleep(1000);
    const header = element(by.css('.corrBreadcrumb'));
    expect(header.getText()).toBe('Setup / Admin / Counter Party');
  });

  it('Counter Party: Should click on Enter New icon, Save and Verify action', async () => {
    element(
      by.css(
        '.dx-toolbar-after .dx-toolbar-button:nth-of-type(2) .dx-button-content'
      )
    ).click();
    browser.sleep(1000);
    element(by.css('[isvalid]')).sendKeys('HBL');
    element(
      by.css(
        'form > div:nth-of-type(2) [class="col-xs-12 col-sm-6 col-md-9"]:nth-of-type(9) [onchange]'
      )
    ).sendKeys('Habib Bank Ltd');

    element(
      by.css(
        'form [class="col-xs-12 col-sm-6 col-md-3"]:nth-of-type(15) .dx-button-content'
      )
    ).click();
    browser.sleep(1000);
    $$('.dx-datagrid-search-panel .dx-texteditor-input').sendKeys('ITALY');
    browser.sleep(1000);
    $$('[aria-describedby] .dx-template-wrapper div').click();
    browser.sleep(1000);

    $$(
      '[class="col-xs-12 col-sm-6 col-md-3"]:nth-of-type(25) .dx-button-content'
    ).click();
    browser.sleep(1000);
    $$(
      '[data-bind] [role="row"]:nth-of-type(2) .dx-template-wrapper div'
    ).click();
    browser.sleep(1000);

    element(by.css('[displayexpr="val"] [aria-haspopup]')).click();
    browser.sleep(1000);
    element(
      by.css(
        '.dx-scrollview-content [role="option"]:nth-of-type(1) .dx-list-item-content'
      )
    ).click();
    browser.sleep(1000);

    $$(
      'form [class="col-xs-12 col-sm-6 col-md-3"]:nth-of-type(27) .dx-button-content'
    ).click();
    browser.sleep(1000);
    // $$('.dx-datagrid-search-panel .dx-texteditor-input').sendKeys('Third');
    // browser.sleep(1000);
    $$(
      '[data-bind] [role="row"]:nth-of-type(3) .dx-template-wrapper div'
    ).click();
    browser.sleep(1000);

    // $$(
    //   'form > div:nth-of-type(2) [class="col-xs-12 col-sm-6 col-md-3"]:nth-of-type(31) [ng-reflect-klass]'
    // ).sendKeys('HBL');

    $$(
      'corr-counterparty-detail .container-fluid:nth-of-type(1) .container-fluid'
    ).click();
    browser.executeScript('window.scrollTo(0,250);');
    browser.sleep(1000);

    $$(
      'form [class="col-xs-12 col-sm-6 col-md-3"]:nth-of-type(61) .dx-button-content'
    ).click();
    browser.sleep(1000);
    $$('.dx-datagrid-search-panel .dx-texteditor-input').sendKeys('Tier1');
    browser.sleep(1000);
    $$('[aria-describedby] .dx-template-wrapper div').click();
    browser.sleep(1000);

    $$(
      'form [class="col-xs-12 col-sm-6 col-md-3"]:nth-of-type(65) .dx-button-content'
    ).click();
    browser.sleep(1000);
    $$(
      '[data-bind] [role="row"]:nth-of-type(1) .dx-template-wrapper div'
    ).click();
    browser.sleep(1000);

    $$('[form]').click();
    browser.sleep(1500);
    expect($$('[formcontrolname="statusDescr"]').getAttribute('value')).toEqual(
      ['ENTERED']
    );
    browser.sleep(1000);

    $$('[placeholder] [aria-haspopup]').click();
    browser.sleep(1000);
    $$(
      '.dx-scrollview-content [role="option"]:nth-of-type(4) .dx-list-item-content'
    ).click();
    browser.sleep(1000);
    expect($$('[formcontrolname="statusDescr"]').getAttribute('value')).toEqual(
      ['VERIFIED']
    );
    browser.sleep(1500);
  });

  it('Counter Party: Should perform Update and Verify action', async () => {
    // $$('[placeholder] [aria-haspopup]').click();
    // browser.sleep(2000);
    // element(by.css('.dx-scrollview-content [role="option"]:nth-of-type(1) .dx-list-item-content')).click();
    element(by.css('[data-item-id="35"] .dx-treeview-item-content')).click();
    browser.sleep(1000);
    element(by.css('input[role="textbox"]')).sendKeys('HBL');
    browser.sleep(1000);
    element(by.css('td:nth-of-type(1) .dx-datagrid-search-text')).click();
    browser.sleep(1000);

    element(
      by.css(
        'form > div:nth-of-type(2) [class="col-xs-12 col-sm-6 col-md-9"]:nth-of-type(9) [onchange]'
      )
    ).clear();
    element(
      by.css(
        'form > div:nth-of-type(2) [class="col-xs-12 col-sm-6 col-md-9"]:nth-of-type(9) [onchange]'
      )
    ).sendKeys('Habib Bank Limited');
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
