import { browser, $$, by, element } from 'protractor';

describe('Protractor Beneficiary', function() {
  it('should click the SETUP - ADMIN - Beneficiary menu', async () => {
    element(by.css('[data-item-id="2"] > div:nth-of-type(2)')).click();
    browser.sleep(500);
    element(by.css('[data-item-id="7"] > div:nth-of-type(2)')).click();
    browser.sleep(1000);
    element(by.css('[data-item-id="36"] .dx-treeview-item-content')).click();
    browser.sleep(1000);
    const header = element(by.css('.corrBreadcrumb'));
    expect(header.getText()).toBe('Setup / Admin / Beneficiary');
  });

  it('Beneficiary: Should click on Enter New icon, Save and Verify action', async () => {
    element(
      by.css(
        '.dx-toolbar-after .dx-toolbar-button:nth-of-type(2) .dx-button-content'
      )
    ).click();
    browser.sleep(1000);

    element(by.css('input#txtCode')).sendKeys('Nestle');
    element(by.css('[formcontrolname="beneName"]')).sendKeys(
      'Nestle Cooperation'
    );

    // element(by.css('[displayexpr='val'] [aria-haspopup]')).click();
    // element(by.css('.dx-scrollview-content [role='option']:nth-of-type(1) .dx-list-item-content')).click();

    element(
      by.css(
        'form [class="col-xs-12 col-sm-6 col-md-3"]:nth-of-type(13) .dx-button-content'
      )
    ).click();
    browser.sleep(1000);
    $$('.dx-datagrid-search-panel .dx-texteditor-input').sendKeys('TFCCCA');
    browser.sleep(1000);
    $$('[aria-describedby] .dx-template-wrapper div').click();
    browser.sleep(1000);

    $$(
      'form [class="col-xs-12 col-sm-6 col-md-3"]:nth-of-type(21) .dx-button-content'
    ).click();
    browser.sleep(1000);
    $$('[role] [role="row"]:nth-of-type(1) .dx-template-wrapper div').click();
    browser.sleep(1000);

    $$('input#txtEMail').sendKeys('abc@email.com');

    element(by.css('[form]')).click();
    browser.sleep(1500);
    expect($$('[formcontrolname="statusDescr"]').getAttribute('value')).toEqual(
      ['ENTERED']
    );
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

  it('Beneficiary: Should perform Update and Verify action', async () => {
    element(by.css('[aria-haspopup]')).click();
    browser.sleep(2000);
    element(
      by.css('div:nth-of-type(1) > .dx-item-content.dx-list-item-content')
    ).click();
    browser.sleep(1000);
    element(by.css('input[role="textbox"]')).sendKeys('Nestle');
    browser.sleep(1000);
    element(by.css('td:nth-of-type(1) .dx-datagrid-search-text')).click();
    browser.sleep(1000);

    element(by.css('[formcontrolname="appName"]')).clear();
    element(by.css('[formcontrolname="appName"]')).sendKeys(
      'Nestle Cooperation1 '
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
