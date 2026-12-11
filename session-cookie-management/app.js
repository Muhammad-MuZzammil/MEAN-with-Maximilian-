const path = require("path");

const express = require("express");
const bodyParser = require("body-parser");
const mongoose = require("mongoose");
const errorController = require("./controllers/error");

const session = require("express-session");
const MongoDBStore = require("connect-mongodb-session")(session);
const User = require("./models/user");
const app = express();

const MONGODB_URI =
  "mongodb+srv://Muzzammil:samsung123@cluster0-xsex6.mongodb.net/shop";
// const MONGODB_URI = "mongodb://localhost/shoppingCart";
// const MONGODB_URI = "mongodb://127.0.0.1:27017/shoppingCart";
// const MONGODB_URI =
//   "mongodb+srv://Muzzammil:samsung123@cluster0.xsex6.mongodb.net/shop?retryWrites=true&w=majority";

const store = new MongoDBStore({
  uri: MONGODB_URI,
  collection: "sessions",
});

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
     
      req.user = user;
      next();
    })
    .catch(err => console.log(err))
})
// app.use(userRoutes)
app.use("/admin", adminRoutes);
app.use(shopRoutes);
app.use(authRoutes);
app.use(errorController.get404);
// app.use((req, res, next, err) => {
//   console.log("Error found")
// });

mongoose
  .connect(MONGODB_URI)
  .then((result) => {
    User.findOne().then((user) => {
      console.log(user, "USER");
      if (!user) {
        const newUser = new User({
          username: "Kane",
          email: "kane@gmail.com",
          cart: {
            items: [],
          },
        });
        newUser.save();
      }
    });
    app.listen(3000);
    // console.log(result);
    console.log("connected");
  })
  .catch((err) => {
    console.log(err);
  });
