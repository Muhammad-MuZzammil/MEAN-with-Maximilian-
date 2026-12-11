const Product = require("../models/product");
const User = require("../models/user");
const Order = require("../models/order");
const pdfDocument = require('pdfkit')
const stripe = require('stripe')('sk_test_51IfLxbJCDjhP84hLdyPtpdgQ2QYVRi7b9YIJGJKEeNCMwTx4DlnZ8iiHukgH169L4FTmmmOo7XohH8fKpVms7gG900eLyc3X1Y');
const fs = require("fs");
const path = require("path")

const ITEMS_PER_PAGE = 1;

exports.getProducts = (req, res, next) => {


  const page = +req.query.page || 1;
  let totalItems;
  // console.log(page,"page")
  // console.log(ITEMS_PER_PAGE,"ITEMS_PER_PAGE")

  Product.find()
    .countDocuments()
    .then(numProducts => {
      totalItems = numProducts;
      return Product.find()
        .skip((page - 1) * ITEMS_PER_PAGE)
        .limit(ITEMS_PER_PAGE);
    })
    .then((products) => {
      res.render("shop/product-list", {
        prods: products,
        pageTitle: "All Products",
        path: "/products",
        currentPage: page,
        hasNextPage: ITEMS_PER_PAGE * page < totalItems,
        hasPreviousPage: page > 1,
        nextPage: page + 1,
        previousPage: page - 1,
        lastPage: Math.ceil(totalItems / ITEMS_PER_PAGE)
        // isAuthenticated: req.isLoggedIn,
      });
    })
    .catch((err) => {
      console.log(err)
      const error = new Error(err);
      error.httpstatusCode = 500
      return next(error)
    })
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

      });
    })
    .catch((err) => {
      console.log(err)
      const error = new Error(err);
      error.httpstatusCode = 500
      return next(error)
    })
};

exports.getIndex = (req, res, next) => {
  const page = +req.query.page || 1;
  let totalItems;
  // console.log(page,"page")
  // console.log(ITEMS_PER_PAGE,"ITEMS_PER_PAGE")

  Product.find()
    .countDocuments()
    .then(numProducts => {
      totalItems = numProducts;
      return Product.find()
        .skip((page - 1) * ITEMS_PER_PAGE)
        .limit(ITEMS_PER_PAGE);
    })
    .then((products) => {
      res.render("shop/index", {
        prods: products,
        pageTitle: "Shop",
        path: "/",
        currentPage: page,
        hasNextPage: ITEMS_PER_PAGE * page < totalItems,
        hasPreviousPage: page > 1,
        nextPage: page + 1,
        previousPage: page - 1,
        lastPage: Math.ceil(totalItems / ITEMS_PER_PAGE)
        // isAuthenticated: req.isLoggedIn,
      });
    })
    .catch((err) => {
      console.log(err)
      const error = new Error(err);
      error.httpstatusCode = 500
      return next(error)
    })
};

exports.getCart = (req, res, next) => {
  req.user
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
      });
    })
    .catch((err) => {
      console.log(err)
      const error = new Error(err);
      error.httpstatusCode = 500
      return next(error)
    })
};

exports.postCart = (req, res, next) => {
  const prodId = req.body.productId;
  Product.findById(prodId)
    .then((product) => {
      console.log(prodId, "prodId");
      // console.log(req.user, "req.user");

      console.log(req.user, "req.user");
      console.log(product, "product");
      // if (req.user) {
      //   return req.user.addToCart(product);
      // }
      return req.user.addToCart(product);
    })
    .then((result) => {
      console.log(result);
      res.redirect("/cart");
    })
    .catch((err) => {
      console.log(err)
      const error = new Error(err);
      error.httpstatusCode = 500
      return next(error)
    })
};

exports.postCartDeleteProduct = (req, res, next) => {
  const prodId = req.body.productId;
  // console.log(typeof prodId,"prodId shop.js")
  // req.user.removeFromCart(prodId).then((result) => {
  req.user.removeFromCart(prodId).then((result) => {
    // console.log(result)

    res.redirect("/cart");
  })
    .catch((err) => {
      console.log(err)
      const error = new Error(err);
      error.httpstatusCode = 500
      return next(error)
    })
};

exports.postOrders = (req, res, next) => {
  console.log(req.user);
  // console.log(req.user);
  let token = req.body.stripeToken;
  let totalSum = 0;
  // `source` is obtained with Stripe.js; see https://stripe.com/docs/payments/accept-a-payment-charges#web-create-token

  // req.user
  req.user
    .populate("cart.items.productId")
    .execPopulate()
    .then((user) => {
      user.cart.items.forEach(p => {
        totalSum += p.quantity * p.productId.price;
      })

      const products = user.cart.items.map((i) => {
        return { quantity: i.quantity, product: { ...i.productId._doc } };
      });

      const order = new Order({
        user: {
          // name: req.user.username,
          // userId: req.user,
          email: req.user.email,
          userId: req.user,
        },
        products: products,
      });
      return order.save();
    })
    .then((result) => {
      // return req.user.clearCart();
      const charge = stripe.charges.create({
        amount: totalSum * 100,
        currency: 'usd',
        source: token,
        description: 'My First Test Charge (created for API docs)',
        metadata: { order_id: result._id.toString() }
      });
      return req.user.clearCart();
    })
    .then(() => {
      res.redirect("/orders");
    })
    .catch((err) => {
      console.log(err)
      const error = new Error(err);
      error.httpstatusCode = 500
      return next(error)
    })
};

exports.getOrders = (req, res, next) => {
  console.log(req.user._id);


  Order.find({ "user.userId": req.user._id }).then((orders) => {
    // Order.find({ 'user.userId': req.user._id }).then((orders) => {
    console.log("Saad");
    console.log(orders, "orders");


    res.render('shop/orders', {
      path: '/orders',
      pageTitle: 'Your Orders',
      orders: orders
    });
  })
    .catch((err) => {
      console.log(err, "ERROR")
      const error = new Error(err);
      error.httpstatusCode = 500
      return next(error)
    });
};

exports.getCheckout = (req, res, next) => {
  req.user
    .populate("cart.items.productId") // cart.items exist in req.user see app.js line 25
    .execPopulate()
    .then((user) => {
      let total = 0;
      console.log("user shop.js controller line 58", user);
      const products = user.cart.items;
      products.forEach(p => {
        console.log(p, "checkout products")
        total += p.quantity * p.productId.price
      })
      res.render("shop/checkout", {
        path: "/checkout",
        pageTitle: "Checkout",
        products: products,
        totalSum: total
        // isAuthenticated: req.isLoggedIn,
      });
    })
    .catch((err) => {
      console.log(err)
      const error = new Error(err);
      error.httpstatusCode = 500
      return next(error)
    })
};

exports.getInvoice = (req, res, next) => {
  const orderId = req.params.orderId;
  Order.findById(orderId)
    .then(order => {
      if (!order) {
        return next(new Error('No order found'));
      }
      if (order.user.userId.toString() !== req.user._id.toString()) {
        return next(new Error('Unauthorized'))
      }
      const invoiceName = 'invoice-' + orderId + '.pdf'
      const invoicePath = path.join('data', 'invoices', invoiceName);


      const pdfDoc = new pdfDocument(); // This also be turn out to be a readable stream.
      res.setHeader('Content-Type', 'application/pdf')
      res.setHeader('Content-Disposition', 'inline; filename="' + invoiceName + '"');
      pdfDoc.pipe(fs.createWriteStream(invoicePath)); // pipe method will take data from pdfDoc and  to forwarded into this => fs.createWriteStream(invoicePath)
      //createWriteStream('this is a place where we want to write anything').
      pdfDoc.pipe(res); // pdfDoc is readable stream and res obj is writeable one.

      pdfDoc.fontSize(26).text("Invoice", {
        underline: true
      }) //This allow us to add a single line of text into the pdfDoc.
      pdfDoc.text('=================');
      let totalPrice = 0;
      order.products.forEach(prod => {
        // totalPrice = totalPrice + prod.quantity * prod.product.price;
        totalPrice += prod.quantity * prod.product.price;
        pdfDoc
          .fontSize(15)
          .text(
            prod.product.title +
            ' - ' +
            prod.quantity +
            ' x ' +
            ' $ ' +
            prod.product.price
          );

      });
      pdfDoc.text('============================')
      pdfDoc.fontSize(20).text('Total Price: $' + totalPrice)
      pdfDoc.end(); // end method will tell node that you have done writing ti the stream.Because we have done at some point. 


      // readFile once read a file then return it. If there is a small file then it would be fine but you should know 1 important fact. If you read a file like this Node will first of all access to a file read athe entire content into memory and then return it with the response, This means that for bigger file this will take very long before a response is sent and your memory on the server might acctually overflow at some point for many incoming requests because it has to read all the data into memory which ofcourse is limited. So reading file data into memory to serve it as a response is not really a good practice, for tiny files it might be ok but for bigger files it cetainly is not. Instead you should be streaming your response data and that is what it will do now so we will comment out readFile code and will not start with streaming it.    
      // fs.readFile(invoicePath, (err, data) => {
      //   if (err) {
      //     return next(err)
      //   }
      //   res.setHeader('Content-Type', 'application/pdf')
      //   res.setHeader('Content-Disposition', 'inline; filename="' + invoiceName + '"'); // show inline (open file on browser)
      //   res.send(data)
      //   // res.setHeader('Content-Disposition','attachment; filename="'+ invoiceName +'"') // show download option

      // });
      // const file = fs.createReadStream(invoicePath); // read stream and node will use that to read and follow step by step in different chunks. 
      //  res.setHeader('Content-Type', 'application/pdf')
      // res.setHeader('Content-Disposition', 'inline; filename="' + invoiceName + '"'); // show inline (open file on browser)
      // file.pipe(res); // pipe method to forward the data that is read in with that stream to my response because the response object (res) is a writeable stream acctually and you can use readable streams (createReadStream) to pipe their outputs into writeable stream (res). Not every object is a writeable stream but response object (res) to be one. response object (res) will be streamed to the browser and will contain the data and the data will be downloaded by the browser step by step. And for large files this is huge advantage because node never has to pre-load all the data into memory but just streams it to declined on the fly. And the most is has to store in one chunk of data. Again we back to streams and buffers. The chunks are what we work with. The buffers basically gives us access to these chunks. And here we dont wait for all the chunks to come togather and concat them in one object, Instead we forward them to the browswer which then is also able to concat the incoming data piece into the final file. CreateReadStream  is recommended way for bigger files.
    })
    .catch(err => next(err))

}
