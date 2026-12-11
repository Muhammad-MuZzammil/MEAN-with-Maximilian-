const crypto = require('crypto'); //here is used for to generate a random bytes used for reset password tokens
const User = require("../models/user");
const bcrypt = require('bcryptjs'); // here is used for compare and hash passwords
const nodemailer = require("nodemailer"); // here is used for mailing 
const sendGridTransport = require('nodemailer-sendgrid-transport'); // here is used for mailing 
const { validationResult } = require('express-validator/check') //used for error validations i.e store validation errors

const transporter = nodemailer.createTransport(sendGridTransport({
  auth: {
// generate api_key from https://app.sendgrid.com
    api_key: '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'
  }
}));

exports.getLogin = (req, res, next) => {
  let message = req.flash('error');
  if (message.length > 0) {
    message = message[0];
  }
  else {
    message = null;
  }
  console.log(message)

  // console.log(req.get("Cookie").split("=")[1]);
  console.log(req.session.isLoggedIn, "auth js 3");
  // const isLoggedIn = req.get("Cookie").split("=")[1];
  res.render("auth/login", {
    path: "/login",
    pageTitle: "Login",
    errorMessage: message,
    oldInput:{email:'',password:''},
    validationErrors:[]

  });
};

exports.getSignup = (req, res, next) => {
  let message = req.flash('error');
  if (message.length > 0) {
    message = message[0];
  }
  else {
    message = null;
  }
  console.log(message)
  res.render("auth/signup", {
    path: "/signup",
    pageTitle: "Signup",
    isAuthenticated: false,
    errorMessage: message,
    oldInput: {
      email: '', password: '',
      confirmPassword: ''
    },
    validationErrors: []
  });
};

exports.postLogin = (req, res, next) => {
  // console.log("AUTH POST LOGIN")
  const email = req.body.email;
  const password = req.body.password;

  const errors = validationResult(req);
console.log(errors.array())
  if (!errors.isEmpty()) {
    return res.status(422).render('auth/login', {
      path: '/login',
      pageTitle: 'Login',
      errorMessage: errors.array()[0].msg,
      oldInput:{email:email,password:password},
    validationErrors:errors.array()

    })
  }

  User.findOne({ email: email })
    .then(user => {
      if (!user) {
        return res.status(422).render('auth/login', {
          path: '/login',
          pageTitle: 'Login',
          errorMessage: 'Invalid email and password',
          oldInput:{email:email,password:password},
        validationErrors:[{param:'email',param:'password'}],
        // validationErrors:[]
    
        })
      }
      bcrypt.compare(password, user.password)
        .then(doMatach => {
          if (doMatach) {
            console.log(user)
            req.session.isLoggedIn = true; // seesion
            req.session.user = user;
            return req.session.save((err) => { // you normally don't need save method but you need to do that 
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
          }
          return res.status(422).render('auth/login', {
            path: '/login',
            pageTitle: 'Login',
            errorMessage: 'Invalid email and password',
            oldInput:{email:email,password:password},
          validationErrors:[]
      
          })
        })
        .catch(err => {
          console.log(err);
          res.redirect('/login')
        })

    })
    .catch((err) =>{
      console.log(err)
      const error = new Error(err); 
      error.httpstatusCode = 500
      return next(error)
    })
  // res.setHeader("Set-Cookie", "loggedIn=true"); //cookie without session
};



exports.postSignup = (req, res, next) => {
  const email = req.body.email;
  let password = req.body.password;
  const confirmPassword = req.body.confirmPassword;
  const errors = validationResult(req);
  // 422 status => validation failed
  if (!errors.isEmpty()) {
    console.log(errors.array())
    
    errors.array().find(e=> console.log(e.param))
    return res.status(422).render("auth/signup", {
      path: "/signup",
      pageTitle: "Signup",
      isAuthenticated: false,
      errorMessage: errors.array()[0].msg,
      oldInput: { email: email, password: password, confirmPassword: confirmPassword },
      validationErrors: errors.array()
    });
  }
  bcrypt
    .hash(password, 8)
    .then(hashedPassword => {
      const user = new User({
        email: email,
        password: hashedPassword,
        cart: { items: [] }
      })
      return user.save();
    })
    .then(result => {
      console.log(result);
      res.redirect("/login")
      return transporter.sendMail({
        to: email,
        from: 'muhammadmuzzammil121@gmail.com',
        subject: 'Signup Succeeded!',
        html: '<h1>You successfully signed up!</h1>'
      })
    })
    .catch((err) =>{
      console.log(err)
      const error = new Error(err); 
      error.httpstatusCode = 500
      return next(error)
    })
};


exports.postLogout = (req, res, next) => {
  req.session.destroy((err) => {
    console.log(err, "auth 20");
    res.redirect("/");
  });


};

exports.getReset = (req, res, next) => {
  let message = req.flash('error');
  if (message.length > 0) {
    message = message[0];
  }
  else {
    message = null;
  }
  res.render("auth/reset", {
    path: "/reset",
    pageTitle: "Reset",
    errorMessage: message
  })
}

exports.postReset = (req, res, next) => {
  crypto.randomBytes(32, (err, buffer) => {
    if (err) {
      console.log(err);
      return res.redirect('/reset');
    }
    const token = buffer.toString('hex');
    User.findOne({ email: req.body.email })
      .then(user => {
        if (!user) {
          req.flash("error", "No account with that email found.")
          return res.redirect('/reset')
        }
        user.resetToken = token;
        user.resetTokenExpiration = Date.now() + 3600000;
        return user.save()
      })
      .then(result => {
        res.redirect("/");
        transporter.sendMail({
          to: req.body.email,
          from: 'muhammadmuzzammil121@gmail.com',
          subject: 'Password reset',
          html: `
              <p>You requested a password reset</p>
              <p>Click this <a href="http://localhost:3000/reset/${token}">link</a> to reset a new password</p>
          `
        })
      })
      .catch((err) =>{
        console.log(err)
        const error = new Error(err); 
        error.httpstatusCode = 500
        return next(error)
      })
  })
}

exports.getNewPassword = (req, res, next) => {
  const token = req.params.token;
  User.findOne({ resetToken: token, resetTokenExpiration: { $gt: Date.now() } })
    .then(user => {
      let message = req.flash('error');
      if (message.length > 0) {
        message = message[0];
      }
      else {
        message = null;
      }
      res.render("auth/new-password", {
        path: "/new-password",
        pageTitle: "New Password",
        errorMessage: message,
        userId: user._id.toString(),
        passwordToken: token,
      })
    })
    .catch((err) =>{
      console.log(err)
      const error = new Error(err); 
      error.httpstatusCode = 500
      return next(error)
    })
}

exports.postNewPassword = (req, res, next) => {
  const newPassword = req.body.password;
  const userId = req.body.userId;
  const passwordToken = req.body.passwordToken;
  let resetUser;

  User.findOne({ resetToken: passwordToken, resetTokenExpiration: { $gt: Date.now() }, _id: userId })
    .then(user => {
      resetUser = user;
      return bcrypt.hash(newPassword, 8)
    })
    .then(hashPassword => {
      resetUser.password = hashPassword;
      resetUser.resetToken = undefined;
      resetUser.resetTokenExpiration = undefined;
      return resetUser.save()
    })
    .then(result => {
      res.redirect("/login");
    })
    .catch((err) =>{
      console.log(err)
      const error = new Error(err); 
      error.httpstatusCode = 500
      return next(error)
    })

}