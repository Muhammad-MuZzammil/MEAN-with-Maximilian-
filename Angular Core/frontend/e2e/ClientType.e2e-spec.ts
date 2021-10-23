import { browser, $$, by, element } from 'protractor';

describe('Protractor Client Type', function() {
  it('should click the SETUP - Type - Client Type menu', async () => {
    // element(by.css('[data-item-id="2"] > div:nth-of-type(2)')).click();
    // $$('[data-item-id="2"] > .dx-treeview-toggle-item-visibility:nth-of-type(2)').click();
    browser
      .actions()
      .doubleClick(
        element(
          by.id(
            '[data-item-id="2"] > .dx-treeview-toggle-item-visibility:nth-of-type(2)'
          )
        )
      )
      .perform();
    browser.sleep(500);
    // element(by.css('[data-item-id="22"] > div:nth-of-type(2)')).click();
    $$('[data-item-id="22"] .dx-treeview-toggle-item-visibility').click();
    browser.sleep(1000);
    browser
      .actions()
      .mouseMove(
        element(by.css('[data-item-id="24"] .dx-treeview-item-content'))
      )
      .click()
      .perform();
    browser.sleep(1000);
    const header = element(by.css('.corrBreadcrumb'));
    expect(header.getText()).toBe('Setup / Type / Client Type');
  });

  it('Client Type: Should click on Enter New icon, Save and Verify action', async () => {
    element(
      by.css(
        '.dx-toolbar-after .dx-toolbar-button:nth-of-type(2) .dx-button-content'
      )
    ).click();
    browser.sleep(1000);

    element(by.css('[formcontrolname="ctCode"]')).sendKeys('BSC');
    element(by.css('[formcontrolname="ctName"]')).sendKeys('Basic Client');

    element(by.css('[form]')).click();
    browser.sleep(1500);
    expect(
      $$('[formcontrolname="statusDescr"]').getAttribute('value')
    ).toEqual(['ENTERED']);
    browser.sleep(1000);

    element(by.css('#ActionSelection [aria-haspopup]')).click();
    browser.sleep(1000);
    element(
      by.css(
        '.dx-scrollview-content [role="option"]:nth-of-type(4) .dx-list-item-content'
      )
    ).click();
    browser.sleep(1000);
    expect(
      $$('[formcontrolname="statusDescr"]').getAttribute('value')
    ).toEqual(['VERIFIED']);
    browser.sleep(1000);
  });

  it('Client Type: Should perform Update and Verify action', async () => {
    element(by.css('[aria-haspopup]')).click();
    browser.sleep(2000);
    element(
      by.css('div:nth-of-type(1) > .dx-item-content.dx-list-item-content')
    ).click();
    browser.sleep(1000);
    element(by.css('input[role="textbox"]')).sendKeys('BSC');
    browser.sleep(1000);
    element(by.css('td:nth-of-type(1) .dx-datagrid-search-text')).click();
    browser.sleep(1000);

    element(by.css('[formcontrolname="ctName"]')).clear();
    element(by.css('[formcontrolname="ctName"]')).sendKeys('Basic Client 1');
    browser.sleep(1000);

    element(by.css('[aria-haspopup]')).click();
    browser.sleep(2000);
    element(
      by.css(
        '.dx-scrollview-content [role="option"]:nth-of-type(4) .dx-list-item-content'
      )
    ).click();
    browser.sleep(1000);
    expect(
      $$('[formcontrolname="statusDescr"]').getAttribute('value')
    ).toEqual(['MODIFIED']);
    browser.sleep(1000);

    element(by.css('[aria-haspopup]')).click();
    browser.sleep(2000);
    element(
      by.css(
        '.dx-scrollview-content [role="option"]:nth-of-type(4) .dx-list-item-content'
      )
    ).click();
    browser.sleep(1000);
    expect(
      $$('[formcontrolname="statusDescr"]').getAttribute('value')
    ).toEqual(['VERIFIED']);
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
