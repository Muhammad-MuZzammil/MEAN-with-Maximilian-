const getDb = require("../util/database").getDb;
class User {
  constructor(username, email) {
    this.name = username;
    this.email = email;
  }

  save() {
    const db = getDb();
    return db.collection("users")
    .insertOne(this)
    .then(res=>{
        console.log("added");
        return res;

    })
    .catch(err=>{
        console.log("err")
    })
  }

  static findById(userId) {}
}

module.exports = User;