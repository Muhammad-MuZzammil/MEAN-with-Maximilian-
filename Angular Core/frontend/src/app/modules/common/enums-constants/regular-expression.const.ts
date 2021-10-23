export const regExpressions = {
  /************ Patterns ***********/
  alphaPattern: '^[A-Za-z0-9]*$', // Only alphabets and numbers excluding any other thing
  Alpha: '^[A-Za-z]*$', // Only alphabets excluding any other thing
  AlphaNumSpace: '^[\\s*[A-Za-z0-9]*\\s*]*$', // Only alphabets numbers and spaces excluding any other thing
  digit: '^[0-9]*$', // Only numbers excluding any other thing
  phonePak: '^(\\+*\\s*(\\d{1,2})*\\s*\\-*\\s*\\d{3}\\s*\\-*\\s*\\d{7})*$',
  emailFormat: '^(\\w+([\\.-]?\\w+)*@\\w+([\\.-]?\\w+)*(\\.\\w{2,3}))*$',
  password: '',
  formatNumber: '^(d+(.){0,1}d*){0,1}$',
  percentWithThreeFraction: '^(\\d{1,3}(\\.\\d{1,3}){0,1}){0,1}$',
  // nonDigitPattern: '^[^0-9]+$',
  // phonePattern: '^+s*1s*(s*[02-9]d{2})s*d{3}s*-s*d{4}$',
  // phoneRules: '{ X: [02-9] }',
  onlyDigits: '^\\d*$',

  // NumMand: '^(-)?\\d+((DecimalSymbol)?\\d*)*$',
  // AlphaMand: '[A-Za-z]+', // Only alphabets excluding any other char like '_'
  // AlpNumMand: '^[\\s]*[^\\s]{1}[\\s\\S]*$', // AlphaNumeric mandatory
  // AlphabetNumericMand: '^\\w+$', // AlphaNumeric mandatory used only for any Object Code
  // AlpNumNonMand: '^[\\s]*[^\\s]{0}[\\s\\S]*$', // AlphaNumeric Non-mandatory
  // DecmMand: '^((-)?\\d*(DigitSymbol)?\\d*)*(DecimalSymbol\\d{0,DecimalPlaces})$', // Decimal Digits mandatory
  // Decm: '^((-)?\\d*(DigitSymbol)?\\d*(DecimalSymbol)?\\d{0,DecimalPlaces})$', // Decimal Digits Non mandatory
  Swift: '^([0-9A-Za-z]{8}([0-9A-Za-z]{0}|[A-Za-z]{3})){0,1}$', // Swift Code Non-mandatory, new rule first 8 alphanumeric
  SwiftMand: '^([0-9A-Za-z]{8}([0-9A-Za-z]{0}|[A-Za-z]{3})){1}$', // Swift Code mandatory
  // Email: '^([\\w-]+(?:\\.[\\w-]+)*@(?:[\\w-]+\\.)+[a-zA-Z]{2,7}){0,1}$', // Email Address Non-mandatory
  // EmailMand: '^([\\w-]+(?:\\.[\\w-]+)*@(?:[\\w-]+\\.)+[a-zA-Z]{2,7}){0,1}$', // Email Address mandatory
  Time: '^(([01][0-9]|2[0-3]):[0-5][0-9]:[0-5][0-9])*$', // Time Non-mandatory
  Percent: '^(([0-9][0-9]|100|[0-9]).[0-9][0-9])*$', // Time Non-mandatory
  // AlpNumMand2000: '^[\\s\\S]{1,2000}$' // AlphaNumeric mandatory
  // Phone: /^(((((\d{3}))|(\d{3}-))\d{3}-\d{4})|(+?\d{2}((-| )\d{1,8}){1,5}))(( x| ext)\d{1,5}){0,1}$/, // Phone No With Extension
  // PhoneN: '/([\+]|[\-]|[\(]|[\)]|[0-9])*$/', // Phone No Without Extension
  // PhoneNumber: '[\+]\d{2}[\(]\d{2}[\)]\d{4}[\-]\d{4}'
  // Path: /[A-Z]:\\[^/:\*\?<>\|]+\.\w{2,6})|(\\{2 }[^/:\*\?<>\|]+\.\w{2,6}/                              // Path
  cronRegularExpression:
    '^(((*|(dd?))(/dd?)?)|(dd?-dd?))(,(((*|(dd?))(/dd?)?)|(dd?-dd?)))*s(((*|(dd?))(/dd?)?)|(dd?-dd?))(,(((*|(dd?))(/dd?)?)|(dd?-dd?)))*s(((*|(dd?))(/dd?)?)|(dd?-dd?))(,(((*|(dd?))(/dd?)?)|(dd?-dd?)))*s(?|(((*|(dd?L?))(/dd?)?)|(dd?L?-dd?L?)|L|(dd?W))(,(((*|(dd?L?))(/dd?)?)|(dd?L?-dd?L?)|L|(dd?W)))*)s(((*|(d|10|11|12|JAN|FEB|MAR|APR|MAY|JUN|JUL|AUG|SEP|OCT|NOV|DEC))(/dd?)?)|((d|10|11|12|JAN|FEB|MAR|APR|MAY|JUN|JUL|AUG|SEP|OCT|NOV|DEC)-(d|10|11|12|JAN|FEB|MAR|APR|MAY|JUN|JUL|AUG|SEP|OCT|NOV|DEC)))(,(((*|(d|10|11|12|JAN|FEB|MAR|APR|MAY|JUN|JUL|AUG|SEP|OCT|NOV|DEC))(/dd?)?)|((d|10|11|12|JAN|FEB|MAR|APR|MAY|JUN|JUL|AUG|SEP|OCT|NOV|DEC)-(d|10|11|12|JAN|FEB|MAR|APR|MAY|JUN|JUL|AUG|SEP|OCT|NOV|DEC))))*s(((*|([0-7]|MON|TUE|WED|THU|FRI|SAT|SUN)L?)(/dd?)?)|(([0-7]|MON|TUE|WED|THU|FRI|SAT|SUN)L?-([0-7]|MON|TUE|WED|THU|FRI|SAT|SUN)L?)|([0-7]|MON|TUE|WED|THU|FRI|SAT|SUN)L?#([1-5]))(,(((*|([0-7]|MON|TUE|WED|THU|FRI|SAT|SUN)L?)(/dd?)?)|(([0-7]|MON|TUE|WED|THU|FRI|SAT|SUN)L?-([0-7]|MON|TUE|WED|THU|FRI|SAT|SUN)L?)|([0-7]|MON|TUE|WED|THU|FRI|SAT|SUN)L?#([1-5])))*$'
};
