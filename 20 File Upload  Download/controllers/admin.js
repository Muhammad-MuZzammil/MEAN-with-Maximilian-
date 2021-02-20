const { validationResult } = require('express-validator/check')
const Product = require("../models/product");
const mongoose = require('mongoose')

exports.getAddProduct = (req, res, next) => {
  res.render("admin/edit-product", {
    pageTitle: "Add Product",
    path: "/admin/add-product",
    editing: false,
    hasError: false,
    errorMessage: null,
    validationErrors:[]
  });
};

exports.postAddProduct = (req, res, next) => {
  
  const title = req.body.title;
  const price = req.body.price;
  const imageUrl = req.file;
  const description = req.body.description;
  const errors = validationResult(req)
console.log(imageUrl)
  if (!errors.isEmpty()) {
    console.log(errors.array())
    return res.status(422).render("admin/edit-product", {
      pageTitle: "Add Product",
      path: "/admin/add-product",
      editing: false,
      hasError: true,
      product: {
        title: title,
        imageUrl: imageUrl,
        price: price,
        description: description
      },
      errorMessage: errors.array()[0].msg,
      validationErrors:errors.array()
    });
  }

  const product = new Product({
    // _id : new mongoose.Types.ObjectId('6017a45720bc0d2e8e43e0e6'),
    title: title,
    price: price,
    imageUrl: imageUrl,
    description: description,
    // userId: req.user,
    userId: req.user,
  });

  product
    .save()
    .then((result) => {
      console.log("Created Product");
      console.log(result);


      res.redirect("/admin/products");
    })
    .catch((err) => {
      // return res.status(500).render("admin/edit-product", { // different types of error handling (1) 
      //   pageTitle: "Add Product",
      //   path: "/admin/add-product",
      //   editing: false,
      //   hasError: true,
      //   product: {
      //     title: title,
      //     imageUrl: imageUrl,
      //     price: price,
      //     description: description
      //   },
      //   errorMessage: 'Database Operation failed, please try again',
      //   validationErrors:[]
      // });
      // res.redirect('/500'); (2)
      const error = new Error(err); //(3)
      error.httpstatusCode = 500
      return next(error)
    });
};

exports.getEditProduct = (req, res, next) => {
  const editMode = req.query.edit;
  if (!editMode) {
    return res.redirect("/");
  }
  const prodId = req.params.productId;
  Product.findById(prodId)
    .then((product) => {
      if (!product) {
        return res.redirect("/");
      }

      res.render("admin/edit-product", {
        pageTitle: "Edit Product",
        path: "/admin/edit-product",
        editing: editMode,
        product: product,
        hasError: false,
        errorMessage: null,
        validationErrors:[]
      });
    })
    .catch((err) => {
      console.log(err);
      const error = new Error(err); 
      error.httpstatusCode = 500
      return next(error)
    });
};

exports.postEditProduct = (req, res, next) => {
  const prodId = req.body.productId;
  const updatedTitle = req.body.title;
  const updatedImageUrl = req.body.imageUrl;
  const updatedPrice = req.body.price;
  const updatedDesc = req.body.description;
  const errors = validationResult(req)




  if (!errors.isEmpty()) {
    return res.status(422).render("admin/edit-product", {
      pageTitle: "Edit Product",
      path: "/admin/edit-product",
      editing: true,
      hasError: true,
      product: {
        title: updatedTitle,
        imageUrl: updatedImageUrl,
        price: updatedPrice,
        description: updatedDesc,
        _id: prodId
      },
      errorMessage: errors.array()[0].msg,
      validationErrors:errors.array()
    });
  }

  Product.findById(prodId)
    .then((product) => {
      (product.title = updatedTitle),
        (product.price = updatedPrice),
        (product.imageUrl = updatedImageUrl),
        (product.description = updatedDesc);
      return product.save();
    })
    .then((result) => {
      console.log(result);
      res.redirect("/admin/products");
    })
    .catch((err) => {
      console.log(err)
      const error = new Error(err); 
      error.httpstatusCode = 500
      return next(error)
    });

  // alternate way to update data
  // Product.findByIdAndUpdate(prodId, {
  //   $set: {
  //     title: updatedTitle,
  //     imageUrl: updatedImageUrl,
  //     price: updatedPrice,
  //     description: updatedDesc
  //   }
  // })
  //   .then(result => {
  //     res.redirect("/admin/products");
  //     console.log("saad", result);
  //   })
  //   .catch(err => console.log(err));

  // Product.updateById(prodId,req.body)
  // updatedProduct
  //   .save()
  //   .then(result => {
  //     res.redirect("/admin/products");
  //   })
  //   .catch(err => {
  //     console.log(err);
  //   });
};

exports.getProducts = (req, res, next) => {
  Product.find({ userId: req.user._id })
    // .select("title price ")
    // .populate("userId",'username')
    .then((products) => {
      // console.log(products)
      res.render("admin/products", {
        prods: products,
        pageTitle: "Admin Products",
        path: "/admin/products",

      });
    })
    .catch((err) => {
      console.log(err);
      const error = new Error(err); 
      error.httpstatusCode = 500
      return next(error)
    });
};

exports.postDeleteProduct = (req, res, next) => {
  const prodId = req.body.productId;
  Product.findByIdAndRemove(prodId)
    .then((result) => {
      console.log(result);
      res.redirect("/admin/products");
    })
    .catch((err) =>{
      console.log(err)
      const error = new Error(err); 
      error.httpstatusCode = 500
      return next(error)
    })
};
