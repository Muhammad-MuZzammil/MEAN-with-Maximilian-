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

//   addToCart(product) {
//     // console.log(this.cart);
//     const cartProductIndex = this.cart.items.findIndex(cp => {
//       return cp.productId.toString() === product._id.toString();
//     });

//     let newQuantity = 1;
//     const updatedCarttItems = [...this.cart.items];

//     if (cartProductIndex >= 0) {
//       newQuantity = this.cart.items[cartProductIndex].quantity + 1;
//       updatedCarttItems[cartProductIndex].quantity = newQuantity;
//     } else {
//       updatedCarttItems.push({
//         productId: new ObjectId(product._id),
//         quantity: newQuantity
//       });
//     }
//     const updateCart = {
//       items: updatedCarttItems
//     };
//     const db = getDb();
//     return db
//       .collection("users")
//       .updateOne(
//         { _id: new ObjectId(this._id) },
//         { $set: { cart: updateCart } }
//       );
//   }

//   // addToCart(product) {
//   //   const updateCart = { items: [{ productId:new ObjectId(product._id), quantity: 1 }] };
//   //   const db = getDb();
//   //   return db.collection("users").updateOne(
//   //     { _id: new ObjectId(this._id) },
//   //     { $set: { cart: updateCart } }
//   //   );
//   // }

//   getCart() {
//     let db = getDb();

//     const productIds = this.cart.items.map(i => {
//       // console.log("this.cart.items.maps kane",i)
//       return i.productId
//     });
//     return db
//       .collection("products")
//       .find({ _id: { $in: productIds } })
//       .toArray()
//       .then(products => {
        
//         return products.map(p => {
//           const resetCart = this.cart.items.filter(cartIem=>{
//             return cartIem.productId.toString() === p._id.toString();
//           })
//           console.log("resetCart", resetCart);
  
//           console.log("products", p._id);
//           // console.log("products.map", p);
//           return {
//             ...p,
//             quantity: resetCart.find(i => {
//               // console.log("this.cart.items.find",i)
//               return i.productId.toString() === p._id.toString();
//             }).quantity
//           };
//         });
//       });
//   }

//   deleteItemFromCart(prodId) {
//     // User.findById(this._id).then(res => {
//     //   const cartItemIndex = res.cart.items.findIndex(i => {
//     //     return i.productId.toString() === prodId.toString();
//     //   });
//     //   res.cart.items.splice(cartItemIndex, 1);
//     //   // console.log(res, "updateCart");

//     // });

//     let updatedCartItems = this.cart.items.filter(item => {
//       return item.productId.toString() !== prodId.toString();
//     });

//     let db = getDb();
//     return db
//       .collection("users")
//       .updateOne(
//         { _id: new ObjectId(this._id) },
//         { $set: { cart: { items: updatedCartItems } } }
//       );
//   }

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
