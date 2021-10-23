import { browser, $$, by, element } from 'protractor';

describe('Protractor Applicant', function() {
  it('APPLICANT: should click the SETUP - ADMIN - Applicant menu', async () => {
    browser.waitForAngularEnabled(false);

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
      .doubleClick(element(by.id('mnu34')))
      .perform();
    browser.sleep(1000);

    const header = element(by.css('.corrBreadcrumb'));
    expect(header.getText()).toBe('Setup / Admin / Applicant');
  });

  it('APPLICANT: Should click on Enter New icon, Save and Verify action', async () => {
    element(
      by.css(
        '.dx-toolbar-after .dx-toolbar-button:nth-of-type(2) .dx-button-content'
      )
    ).click();
    browser.sleep(1000);

    element(by.css('[formcontrolname="appCode"]')).sendKeys('Nestle');
    element(by.css('[formcontrolname="appName"]')).sendKeys(
      'Nestle Cooperation'
    );
    $$('[formcontrolname="appType"]').click();
    // element(by.css('[displayexpr="val"] [aria-haspopup]')).click();
    element(
      by.css(
        '.dx-scrollview-content [role="option"]:nth-of-type(1) .dx-list-item-content'
      )
    ).click();
    console.log($$('[formcontrolname="appType"]').values);
    // element(
    //   by.css(
    //     '#divSubTab0 [class="col-xs-12 col-sm-6 col-md-3"]:nth-of-type(13) .dx-button-content'

    //   )
    // ).click();
    browser.sleep(1000);
    $$('.dx-datagrid-search-panel .dx-texteditor-input').sendKeys('TFCCCA');
    browser.sleep(1000);
    $$('[aria-describedby] .dx-template-wrapper div').click();
    browser.sleep(1000);

    $$(
      //   '#divSubTab0 [class="col-xs-12 col-sm-6 col-md-3"]:nth-of-type(14) .dx-button-content'
      //   ,
      '#divSubTab0 [class="col-xs-12 col-sm-6 col-md-3"]:nth-of-type(21) .dx-button-content'
    ).click();
    browser.sleep(1000);
    $$('[role] [role="row"]:nth-of-type(1) .dx-template-wrapper div').click();
    browser.sleep(1000);

    $$('input#txtEMail').sendKeys('abc@email.com');
    browser.sleep(1000);

    element(by.css('[form]')).click();
    browser.sleep(1500);
    expect(
      $$('[formcontrolname="statusDescr"]').getAttribute('value')
    ).toEqual(['Entered']);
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
    ).toEqual(['Verified']);
    browser.sleep(1000);
  });

  it('APPLICANT: Should perform Update and Verify action', async () => {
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
    expect(
      $$('[formcontrolname="statusDescr"]').getAttribute('value')
    ).toEqual(['Modified']);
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
    ).toEqual(['Verified']);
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
