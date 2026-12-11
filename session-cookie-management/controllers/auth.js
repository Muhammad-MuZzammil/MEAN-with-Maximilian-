
const User = require("../models/user");

exports.getLogin = (req, res, next) => {
  // console.log(req.get("Cookie").split("=")[1]);
  console.log(req.session.isLoggedIn, "auth js 3");
  // const isLoggedIn = req.get("Cookie").split("=")[1];
  res.render("auth/login", {
    path: "/login",
    pageTitle: "Login",
    isAuthenticated: req.session.isLoggedIn
  });
};

exports.postLogin = (req, res, next) => {
  // console.log("AUTH POST LOGIN")
  User.findById("5ed522631d81712cbc01abff")
    .then(user => {
      console.log(user)
      req.session.isLoggedIn = true; // seesion
      req.session.user = user;
      req.session.save((err)=>{ // you normally don't need save method but you need to do that 
      // when you need to be sure that your session was created before you continue because here
      //  you can pass function that will be called once you are done saving the session
      // Normally you dont need to call that but you need to call it if you need that guarantee
      // which typically is the case when you do redirect for example because in such scenario 
      //  the redirect will be fired independent from the session being saved. And therefore 
      // the redirect might be finished and the new page might be rendered befire your session
      //  was updated on the server and in the database.  
        console.log(err);
        res.redirect("/")
      })
    })
    .catch(err => console.log(err))
  // res.setHeader("Set-Cookie", "loggedIn=true"); //cookie without session
};

exports.postLogout = (req, res, next) => {
  req.session.destroy((err) => {
    console.log(err, "auth 20");
    res.redirect("/");
  });
};
