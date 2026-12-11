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


app.set("view engine", "ejs");
app.set("views", "views");


const adminRoutes = require("./routes/admin");
const shopRoutes = require("./routes/shop");
const authRoutes = require("./routes/auth");
// const userRoutes = require("./routes/user");

app.use(bodyParser.urlencoded({ extended: false }));
app.use(express.static(path.join(__dirname, "public")));

app.use(
  session({
    secret: "my secret",
    resave: false,
    saveUninitialized: false,
    store: store,
  })
);

app.use(csrfProtection);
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


app.use((req, res, next) => {
  // console.log("Req Session MIddleware")

  if (!req.session.user) {
    return next();
  }

  User.findById(req.session.user._id)
    .then(user => {
      if (!user) {
        return next();
      }
      req.user = user;
      next();
    })
    .catch(err => {
      // console.log(err)
      //Error handling: handling errors with throw new Error in catch block 
      // is good thing because this ensures that we can continue with code 
      //that we can handle gracefully 
      // In node express application we could send the error response here which
      //renders a valid page without crashing everything but which informs the user 
      // that something bad happened and in the end the express validator package
      //does for us with out "thrown an error, when the throw error in the end 
      // express validator cathces and then just add it to its error  array
      // and allow us to read that list of errors it caught so that is what 
      //happened behind the scene."
      throw new Error(err) //
    })
})
// locals used for global object which can be available on any ejs file.
app.use((req, res, next) => {
  res.locals.isAuthenticated = req.session.isLoggedIn;
  res.locals.csrfToken = req.csrfToken();
  next();
})

app.use("/admin", adminRoutes);
app.use(shopRoutes);
app.use(authRoutes);
app.use(errorController.get404);
// app.use((req, res, next, err) => {
//   console.log("Error found")
// });

mongoose
  .connect(MONGODB_URI, { useNewUrlParser: true })
  .then((result) => {
    app.listen(3000);
    // console.log(result);
    console.log("connected");
  })
  .catch((err) => {
    console.log(err);
  });
