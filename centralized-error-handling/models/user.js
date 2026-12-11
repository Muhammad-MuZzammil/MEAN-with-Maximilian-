const Product = require("../models/product");
const mongoose = require("mongoose");
const Schema = mongoose.Schema;

const userSchema = new Schema({
  
  email: {
    type: String,
    required: true,
  },
  password:{
    type:String,
    required:true,
  },
  resetToken:String,
  resetTokenExpiration:Date,
  cart: {
    items: [
      {
        productId: {
          type: Schema.Types.ObjectId,
          ref: "Product",
          required: true,
        },
        quantity: { type: Number, required: true },
      },
    ],
  },
});

// const mongodb = require("mongodb");
// const getDb = require("../util/database").getDb;
// const ObjectId = mongodb.ObjectId;
// class User {
//   constructor(username, email, cart, id) {
//     this.name = username;
//     this.email = email;
//     this.cart = cart; // {items:[]}
//     this._id = id;
//   }

//   save() {
//     const db = getDb();
//     return db.collection("users").insertOne(this);
//   }

userSchema.methods.addToCart = function (product) {
  const cartProductIndex = this.cart.items.findIndex((cp) => {
    console.log(cp, "cp");
    return cp.productId.toString() === product._id.toString();
  });
  console.log(cartProductIndex, "Index");

  let newQuantity = 1;
  const updatedCarttItems = [...this.cart.items];

  if (cartProductIndex >= 0) {
    newQuantity = this.cart.items[cartProductIndex].quantity + 1;
    updatedCarttItems[cartProductIndex].quantity = newQuantity;
  } else {
    updatedCarttItems.push({
      productId: product._id,
      quantity: newQuantity,
    });
  }
  const updatedCart = {
    items: updatedCarttItems,
  };
  this.cart = updatedCart;
  return this.save();
};

//   // addToCart(product) {
//   //   const updateCart = { items: [{ productId:new ObjectId(product._id), quantity: 1 }] };
//   //   const db = getDb();
//   //   return db.collection("users").updateOne(
//   //     { _id: new ObjectId(this._id) },
//   //     { $set: { cart: updateCart } }
//   //   );
//   // }

// userSchema.methods.getCart = function() {
//   const productIds = this.cart.items.map(i => {
//     return i.productId;
//   });

//   return Product.find({ _id: { $in: productIds } }).then(products => {
//     return products.map(p => {

//         // console.log("p", p);
//         const resetCart = this.cart.items.filter(cartItem => {
//         return cartItem.productId.toString() === p._id.toString();
//       });
//     //   console.log("resetCart", resetCart);

//       return {
//         ...p,
//         quantity: resetCart.find(i => {
//           // console.log("this.cart.items.find",i)
//           return i.productId.toString() === p._id.toString();
//         }).quantity
//       };
//     });
//   });
// };

userSchema.methods.removeFromCart = function (prodId) {
  const updatedCartItem = this.cart.items.filter((item) => {
    // console.log(typeof item.productId, "item.productId");

    return item.productId.toString() !== prodId.toString();
  });
  this.cart.items = updatedCartItem;
  return this.save();
  // this.cart
  // User.findById(this._id).then(res => {
  //   const cartItemIndex = res.cart.items.findIndex(i => {
  //     return i.productId.toString() === prodId.toString();
  //   });
  //   res.cart.items.splice(cartItemIndex, 1);

  // });

  // let updatedCartItems = this.cart.items.filter(item => {
  //   return item.productId.toString() !== prodId.toString();
  // });

  // let db = getDb();
  // return db
  //   .collection("users")
  //   .updateOne(
  //     { _id: new ObjectId(this._id) },
  //     { $set: { cart: { items: updatedCartItems } } }
  //   );
};

userSchema.methods.clearCart = function () {
  this.cart = { items: [] };
  return this.save();
};

//   addOrder() {
//     let db = getDb();
//     // console.log("this",this);
//     return this.getCart().then(products => {
//       let order = {
//         items: products,
//         user: {
//           _id: new ObjectId(this._id),
//           name: this.name
//         }
//       };
//       // console.log(orders);
//       return db
//         .collection("orders")
//         .insertOne(order)
//         .then(result => {
//           this.cart = { items: [] };
//           return db
//             .collection("users")
//             .updateOne(
//               { _id: new ObjectId(this._id) },
//               { $set: { cart: { items: [] } } }
//             );
//         });
//     });
//   }
//   getOrder() {
//     let db = getDb();
//     return db
//       .collection("orders")
//       .find({'user._id': new ObjectId(this._id)})
//       .toArray()

//   }
//   static findById(userId) {
//     const db = getDb();
//     return db
//       .collection("users")
//       .findOne({ _id: new ObjectId(userId) })
//       .then(user => {
//         // console.log(user);
//         return user;
//       })
//       .catch(err => console.log(err));

//     // .find({ _id: new ObjectId(userId) })
//     // .next();
//   }
// }

// module.exports = User;
module.exports = mongoose.model("User", userSchema);
