const Product = require("../models/product");
const User = require("../models/user");
const Order = require("../models/order");

exports.getProducts = (req, res, next) => {
  Product.find()
    .then((products) => {
      res.render("shop/product-list", {
        prods: products,
        pageTitle: "All Products",
        path: "/products",
        isAuthenticated: req.session.isLoggedIn,
        // isAuthenticated: req.isLoggedIn,
      });
    })
    .catch((err) => {
      console.log(err);
    });
};

exports.getProduct = (req, res, next) => {
  const prodId = req.params.productId;
  Product.findById(prodId)
    .then((product) => {
      // console.log(product)
      res.render("shop/product-detail", {
        product: product,
        pageTitle: product.title,
        path: "/products",
        // isAuthenticated: req.isLoggedIn,
        isAuthenticated: req.session.isLoggedIn,
      });
    })
    .catch((err) => console.log(err));
};

exports.getIndex = (req, res, next) => {
  Product.find()
    .then((products) => {
      res.render("shop/index", {
        prods: products,
        pageTitle: "Shop",
        path: "/",
        // isAuthenticated: req.isLoggedIn,
        isAuthenticated: req.session.isLoggedIn,
      });
    })
    .catch((err) => {
      console.log(err);
    });
};

exports.getCart = (req, res, next) => {
  req.session.user
    .populate("cart.items.productId") // cart.items exist in req.user see app.js line 25
    .execPopulate()
    .then((user) => {
      console.log("user shop.js controller line 58", user);
      const products = user.cart.items;
      res.render("shop/cart", {
        path: "/cart",
        pageTitle: "Your Cart",
        products: products,
        // isAuthenticated: req.isLoggedIn,
        isAuthenticated: req.session.isLoggedIn,
      });
    })
    .catch((err) => console.log(err));
};

exports.postCart = (req, res, next) => {
  const prodId = req.body.productId;
  Product.findById(prodId)
    .then((product) => {
      console.log(prodId, "prodId");
      // console.log(req.user, "req.user");

      console.log(req.session.user, "req.user");
      console.log(product, "product");
      // if (req.user) {
      //   return req.user.addToCart(product);
      // }
      return req.session.user.addToCart(product);
    })
    .then((result) => {
      console.log(result);
      res.redirect("/cart");
    })
    .catch((err) => console.log(err));
};

exports.postCartDeleteProduct = (req, res, next) => {
  const prodId = req.body.productId;
  // console.log(typeof prodId,"prodId shop.js")
  // req.user.removeFromCart(prodId).then((result) => {
  req.session.user.removeFromCart(prodId).then((result) => {
    // console.log(result)

    res.redirect("/cart");
  });
};

exports.postOrders = (req, res, next) => {
  console.log(req.session.user);
  // console.log(req.user);

  // req.user
  req.session.user
    .populate("cart.items.productId")
    .execPopulate()
    .then((user) => {
      const products = user.cart.items.map((i) => {
        return { quantity: i.quantity, product: { ...i.productId._doc } };
      });

      const order = new Order({
        user: {
          // name: req.user.username,
          // userId: req.user,
          name: req.session.user.username,
          userId: req.session.user,
        },
        products: products,
      });
      return order.save();
    })
    .then((result) => {
      // return req.user.clearCart();
      return req.session.user.clearCart();
    })
    .then(() => {
      res.redirect("/orders");
    })
    .catch((err) => {
      console.log(err);
    });
};

exports.getOrders = (req, res, next) => {
  // console.log(req.user);
  console.log(req.session.user);

  // Order.find({ "user.userId": req.user._id }).then((orders) => {
  Order.find({ "user.userId": req.session.user._id }).then((orders) => {
    console.log("Saad");
    console.log(orders);
    res.render("shop/orders", {
      path: "/orders",
      pageTitle: "Your Orders",
      orders: orders,
      // isAuthenticated: req.isLoggedIn,
      isAuthenticated: req.session.isLoggedIn,
    });
  });
};

exports.getCheckout = (req, res, next) => {
  res.render("shop/checkout", {
    path: "/checkout",
    pageTitle: "Checkout",
    // isAuthenticated: req.isLoggedIn,
    isAuthenticated: req.session.isLoggedIn,
  });
};
