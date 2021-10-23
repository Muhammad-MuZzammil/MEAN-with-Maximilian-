import { browser, by, element } from 'protractor';

export class CorrRiskUIPage {
  navigateTo() {
    return browser.get('http://localhost:4200/');
  }

  getParagraphText() {
    return element(by.css('h2')).getText();
  }
}
