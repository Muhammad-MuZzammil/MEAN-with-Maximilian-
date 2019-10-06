const db = require("../util/database");
const Cart = require("./cart");

const getDb = require("../util/database").getDb;

class Product {
  constructor(title, imageUrl, description, price) {
    this.title = title;
    this.price = price;
    this.description = description;
    this.imageUrl = imageUrl;
  }

  save() {
    const db = getDb();
    return db.collection("products")
    .insertOne(this)
      .then(result => {
        console.log(result);
      })
      .catch(err => {
        console.log(err);
      });
  }

  // static deleteById(id) {}

  // static fetchAll() {
  //   return db.execute("SELECT* FROM products");
  // }

  // static findById(id) {
  //   return db.execute("SELECT * FROM products WHERE products.id = ?", [id]);
  // }
};
module.exports = Product