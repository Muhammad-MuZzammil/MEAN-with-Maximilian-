import { browser, $$, by, element } from 'protractor';

describe('Protractor Customer Group', function() {
  it('should click the SETUP - ADMIN - Customer Group menu', async () => {
    element(by.css('[data-item-id="2"] > div:nth-of-type(2)')).click();
    browser.sleep(500);
    element(by.css('[data-item-id="7"] > div:nth-of-type(2)')).click();
    browser.sleep(1000);
    element(by.css('[data-item-id="21"] .dx-treeview-item-content')).click();
    browser.sleep(1000);
    const header = element(by.css('.corrBreadcrumb'));
    expect(header.getText()).toBe('Setup / Admin / Customer Group');
  });

  it('Customer Group: Should click on Enter New icon, Save and Verify action', async () => {
    element(
      by.css(
        '.dx-toolbar-after .dx-toolbar-button:nth-of-type(2) .dx-button-content'
      )
    ).click();
    browser.sleep(1000);
    element(by.css('[formcontrolname="sysSeq"]')).sendKeys('123');
    element(by.css('input#txtCode')).sendKeys('TestGroup');
    element(by.css('input#txtName')).sendKeys('Test Customer Group');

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

  it('Customer Group: Should perform Update and Verify action', async () => {
    element(by.css('[aria-haspopup]')).click();
    browser.sleep(2000);
    element(
      by.css('div:nth-of-type(1) > .dx-item-content.dx-list-item-content')
    ).click();
    browser.sleep(1000);
    element(by.css('input[role="textbox"]')).sendKeys('TestGroup');
    browser.sleep(1000);
    element(by.css('td:nth-of-type(1) .dx-datagrid-search-text')).click();
    browser.sleep(1000);

    element(by.css('input#txtName')).clear();
    element(by.css('input#txtName')).sendKeys('Test Customer Group 1');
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
