const path = require("path");

const express = require("express");
const bodyParser = require("body-parser");
const mongoose = require("mongoose");
const errorController = require("./controllers/error");

const session = require("express-session");
const MongoDBStore = require("connect-mongodb-session")(session);
const User = require("./models/user");
const app = express();
const csrf = require('csurf'); // combine with every os req secure sessions and protect from fishing attacks or broot force attack
const flash = require('connect-flash'); //to show error on screen used for validation.
const multer = require('multer')

const shopController = require("./controllers/shop");

const isAuth = require("./middleware/is-auth")


const MONGODB_URI =
  "mongodb://Muzzammil:samsung123@cluster0-shard-00-00.xsex6.mongodb.net:27017,cluster0-shard-00-01.xsex6.mongodb.net:27017,cluster0-shard-00-02.xsex6.mongodb.net:27017/shop?replicaSet=Cluster0-shard-0&ssl=true&authSource=admin";
// "mongodb+srv://Muzzammil:samsung123@cluster0.xsex6.mongodb.net/shop";
// const MONGODB_URI = "mongodb://localhost/shoppingCart";
// const MONGODB_URI = "mongodb://127.0.0.1:27017/shoppingCart";
// const MONGODB_URI =
//   "mongodb+srv://Muzzammil:samsung123@cluster0.xsex6.mongodb.net/shop?retryWrites=true&w=majority";

const store = new MongoDBStore({
  uri: MONGODB_URI,
  collection: "sessions",
});
const csrfProtection = csrf();

const fileStorage = multer.diskStorage({
  destination: (req, file, cb) => {
    cb(null, 'images');
  },
  filename: (req, file, cb) => {
    cb(null, new Date().toISOString() + '-' + file.originalname);
  }
});

const fileFilter = (req, file, cb) => {
  if (
    file.mimetype === 'image/png' ||
    file.mimetype === 'image/jpg' ||
    file.mimetype === 'image/jpeg'
  ) {
    cb(null, true);
  } else {
    cb(null, false);
  }
};

app.set("view engine", "ejs");
app.set("views", "views");


const adminRoutes = require("./routes/admin");
const shopRoutes = require("./routes/shop");
const authRoutes = require("./routes/auth");
// const userRoutes = require("./routes/user");

app.use(bodyParser.urlencoded({ extended: false }));
app.use(
  multer({ storage: fileStorage, fileFilter: fileFilter }).single('image') // single means we use only one file in the form and the input name is image
);
app.use(express.static(path.join(__dirname, 'public')));
app.use('/images',express.static(path.join(__dirname, 'images')));

app.use(
  session({
    secret: 'my secret',
    resave: false,
    saveUninitialized: false,
    store: store
  })
);
// app.use(csrfProtection);
app.use(flash());


// secret:"my secret" ==> This will used for signing the hash which secretly stores 
// our ID in cookie.IN production secrect should be long string value.

// resave : false ==> this meanse that the session will not be saved on every 
// request that is done so on every response that is sent, but only if something 
// changed in the session. This will obivously improve performance and so on.

// saveUninitialized : false ==> This will also basically ensure that session 
// gets saved for a request where it does not need to be saved because nothing was changed about it.
//  other parameters of session middleware like cookies :{maxAge or expireies etc}.
// store : here is our session data will be stored.
// app.use((req, res, next) => {
//   User.findById("5ed522631d81712cbc01abff")
//     .then((user) => {
//       console.log(user, "user app.js 57");
//       req.user = user;
//       // req.session.user = user;
//       console.log(req.user, "req.user");
//       next();
//     })
//     .catch((err) => {
//       console.log(err, "ERROR");
//     });
// });


// locals used for global object which can be available on any ejs file.
app.use((req, res, next) => {
  console.log(req.session.isLoggedIn, 'app.js 108')
  res.locals.isAuthenticated = req.session.isLoggedIn;
  // res.locals.csrfToken = req.csrfToken();
  next();
});




app.use((req, res, next) => {
  //   // * key point outsude then,catch and callback or in sunc code you have to call throw new error in async code (then,catch,callback) you have to call next new Error(err). 
  //   // console.log("Req Session MIddleware")
  //   //throw new Error('sync Dummy') // In synchronous code outside then and catch and callbacks you  (throw new Error) and express will detect and execute your next error handling middleware . 

  // throw new Error('Sync Dummy');
  if (!req.session.user) {
    return next();
  }
  User.findById(req.session.user._id)
    .then(user => {
      //       //throw new Error('Dummy')

      if (!user) {
        return next();
      }
      req.user = user;
      next();
    })
    .catch(err => {
      next(new Error(err));
      // console.log(err)
      //       //throw new Error('') // insight of callback , then and catch throw will not work however, insight of that you have to use next() like this 
      //       next(new Error(err)) // so this can detect express global middleware again 
    });
});
app.post("/create-order", isAuth, shopController.postOrders);

app.use(csrfProtection);
app.use((req, res, next) => {
  console.log(req.session.isLoggedIn, 'app.js 108')
  // res.locals.isAuthenticated = req.session.isLoggedIn;
  res.locals.csrfToken = req.csrfToken();
  next();
});

app.use('/admin', adminRoutes);
app.use(shopRoutes);
app.use(authRoutes);

app.get('/500', errorController.get500);

app.use(errorController.get404);

app.use((error, req, res, next) => {

  // you should avoid infinite loop  triggered through your error handling middleware as we see initially here.
  // res.status(error.httpStatusCode).render(...) you can send more info from controller and you can used that info here with error parameter.
  // res.redirect('/500') redirect generates a new request thats why it creates a infinite loop with csrf token middleware so we switch csrf token position before the user fetch anything.

  // res.status(error.httpStatusCode).render(...);
  // res.redirect('/500');
  console.log(error)
  res.status(500).render('500', {
    pageTitle: 'Error!',
    path: '/500',
    isAuthenticated: req.session.isLoggedIn
  });
});




mongoose
  .connect(MONGODB_URI)
  .then(result => {

    app.listen(3000);
    console.log("Connected ...")
  })
  .catch(err => {
    console.log(err);
  });

