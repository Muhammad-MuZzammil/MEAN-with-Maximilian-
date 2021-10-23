// Protractor configuration file, see link for more information
// https://github.com/angular/protractor/blob/master/lib/config.ts

exports.config = {
  allScriptsTimeout: 11000,
  specs: [
    //'./e2e/**/*.e2e-spec.ts'
     './e2e/**/app.e2e-spec.ts', './e2e/**/Collateral.e2e-spec.ts'
  ],
  capabilities: {
    // 'shardTestFiles': true,
    // 'maxInstances': 0,
    'browserName': 'chrome',
    'chromeOptions': {
      'args': ['--disable-web-security', '--allow-nacl-crxfs-api','--Access-Control-Allow-Origin', '--disable-browser-side-navigation']
    }
    // 'chromeOptions': {
    //   'args': ['--disable-web-security', '--user-data-dir=~/.e2e-chrome-profile']
    // }
    // // *************For Headless mode */
    // chromeOptions: {
    //   binary: process.env.CHROME_BIN,
    //   args: ['--headless', '--no-sandbox']
    //   }
  },
  directConnect: true,
  //  ignoreSynchronization = true,
  // baseUrl: 'http://localhost:4200/',
  framework: 'jasmine2',
  jasmineNodeOpts: {
    showColors: true,
    defaultTimeoutInterval: 300000,
    print: function() {}
  },
  onPrepare() {
    require('ts-node').register({
      project: 'e2e/tsconfig.e2e.json'
    });
    
    const { SpecReporter } = require('jasmine-spec-reporter');

    jasmine.getEnv().addReporter(new SpecReporter({ spec: { displayStacktrace: true } }));
    var Jasmine2HtmlReporter = require('protractor-jasmine2-html-reporter');
    jasmine.getEnv().addReporter(
      new Jasmine2HtmlReporter({
        savePath: './Reports/',                      //Default folder: ./
        cleanDestination: true,                     //This option, if false, will not delete the reports or screenshots before each test run.Default is true.
        screenshotsFolder: 'images',               //Default folder: screenshots.
        fixedScreenshotName: true,                //Choose between random names and fixed ones.
        fileNamePrefix: 'Prefix',                //Filename for html report.Default is nothing.
        fileName: 'MyReportName',               //This will be the name used for the html file generated thanks to this tool.Default is htmlReport.
        fileNameSeparator: '-',                //This will set the separator between filename elements, for example, prefix, sufix etc.Default is -.
        fileNameDateSuffix: true,             //Datetime information to be added in the name of the report. This will be placed after the fileNameSuffix if it exists. The format is: YYYYMMDD HHMMSS,MILL -> 20161230 133323,728.Default is false
        takeScreenshots: true,               //When this option is enabled, reporter will create screenshots for specs. Default is true.
        takeScreenshotsOnlyOnFailures: false,//This option allows you to choose if create screenshots always or only when failures. If you disable screenshots, obviously this option will not be taken into account.Default is false (So screenshots are always generated)
        consolidate: true,                //This option allow you to create a single file for each reporter.  Default is true
        consolidateAll: true,
        showPassed: true                 //This option, if false, will show only failures.Default is true
      })
    );
    
    const JasmineConsoleReporter = require('jasmine-console-reporter');
    const reporter = new JasmineConsoleReporter({
      colors: 1,           // (0|false)|(1|true)|2
      cleanStack: 1,       // (0|false)|(1|true)|2|3
      verbosity: 4,        // (0|false)|1|2|(3|true)|4|Object
      listStyle: 'indent', // "flat"|"indent"
      timeUnit: 'ms',      // "ms"|"ns"|"s"
      timeThreshold: { ok: 500, warn: 1000, ouch: 3000 }, // Object|Number
      activity: false,     // boolean or string ("dots"|"star"|"flip"|"bouncingBar"|...)
      emoji: true,
      beep: true
    });

    let jasmine2 = require('jasmine-core');

    // Override build expectation result: Passed string problem
    
    let buildExpectationResult = jasmine2.buildExpectationResult();
    jasmine2.buildExpectationResult = function() {
      function buildExpectationResultWrapper(options) {
        let message = options ? options.message : '';
        let result = buildExpectationResult(options);
        if (result.passed && message) {
          result.message = message;
        }
    
        return result;
      }
      return buildExpectationResultWrapper;
    }
  }
};
