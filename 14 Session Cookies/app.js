const path = require("path");

const express = require("express");
const bodyParser = require("body-parser");
const mongoose = require("mongoose");
const errorController = require("./controllers/error");
const app = express();

const User = require("./models/user");

app.set("view engine", "ejs");
app.set("views", "views");

const adminRoutes = require("./routes/admin");
const shopRoutes = require("./routes/shop");
const authRoutes = require("./routes/auth");
// const userRoutes = require("./routes/user");

app.use(bodyParser.urlencoded({ extended: false }));
app.use(express.static(path.join(__dirname, "public")));

app.use((req, res, next) => {
  User.findById("5ed522631d81712cbc01abff")
    .then((user) => {
      // console.log(user)
      req.user = user;
      next();
    })
    .catch((err) => {
      console.log(err);
    });
});

// app.use(userRoutes)
app.use("/admin", adminRoutes);
app.use(shopRoutes);
app.use(authRoutes);
app.use(errorController.get404);
// app.use((req, res, next, err) => {
//   console.log("Error found")
// });

mongoose
  .connect(
    "mongodb+srv://Muzzammil:samsung123@cluster0-xsex6.mongodb.net/shop?retryWrites=true&w=majority"
  )
  .then((result) => {
    User.findOne().then((user) => {
      console.log(user);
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
