const User = require("../models/user");

exports.getUser = (req, res, next) => {
  let userId = req.params.userId;
  // console.log(userId)
  User.findById(userId)
  .then(result=>{
    res.send(result)
  })
  .catch(err=>console.log(err))
};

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
