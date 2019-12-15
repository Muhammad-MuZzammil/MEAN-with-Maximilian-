const path = require("path");

const express = require("express");
const bodyParser = require("body-parser");

const errorController = require("./controllers/error");
const mongoConnect = require("./util/database").mongoConnect;
const app = express();

const User = require("./models/user");

app.set("view engine", "ejs");
app.set("views", "views");

const adminRoutes = require("./routes/admin");
const shopRoutes = require("./routes/shop");
// const userRoutes = require("./routes/user");

app.use(bodyParser.urlencoded({ extended: false }));
app.use(express.static(path.join(__dirname, "public")));

app.use((req, res, next) => {
  User.findById("5de7f2fe1a323927140a0438")
    .then(user => {
      req.user = new User(user.name,user.email,user.cart,user._id);
      next();
    })
    .catch(err => {
      console.log(err);
    });
});

// app.use(userRoutes)
app.use("/admin", adminRoutes);
app.use(shopRoutes);
app.use(errorController.get404);
// app.use((req, res, next, err) => {
//   console.log("Error found")
// });

mongoConnect(client => {
  app.listen(3000);
  // console.log("client=============>",client)
});
