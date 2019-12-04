const User = require("../models/user");

exports.getUser = (req, res, next) => {};

exports.postUser = (req, res, next) => {
  let username = req.body.username;
  let email = req.body.email;

  let user = new User(username, email);
  user
    .save()
    .then(res => {
      console.log("PostUser");
    })
    .catch(err => {
      console.log(err);
    });
};
