const express = require("express");
const router = express.Router();
// check will check everywhere like body,params, cookie,header etc. But you can also use just body, just params , just header etc.
const { check, body } = require("express-validator/check")
const authController = require("../controllers/auth.js");
const User = require('../models/user');
router.get("/login", authController.getLogin);
router.post("/login", [
    body('email')
        .isEmail()
        .normalizeEmail()
        .withMessage('Please enter a valid email address'),
    body('password', 'Password has to be valid')
        .isLength({ min: 4 })
        .isAlphanumeric()
        .trim()
], authController.postLogin);

router.post("/logout", authController.postLogout);

router.get("/signup", authController.getSignup);
router.post("/signup",
    [
        // express validator package will check (custom validator) to return true and false to return throw an error and to return a Promise, If its a promise like in this case then express validator will wait for this promise to be fullfiled and if it fullfills with in our case nothing so basically no errors then it creates this validation as successful if it resolve some rejection and though which will happen if we make it into the if block (if(userDoc)) then express validator will detect this rejection and will store this as an error. This msg will then be stored as an error msg and this is how we can add our own async validation.  
        check('email')
            .isEmail()
            .withMessage("Please enter a valid email.")
            .normalizeEmail()
            .custom((value, { req }) => {
                // if (value === 'saad1@gmail.com') {
                //     throw new Error('This email is forbidden')
                // }
                // return true;


                return User.findOne({ email: value })
                    .then(userDOc => {
                        if (userDOc) {
                            return Promise.reject('E-Mail exists already, please pick a different one.')
                        }
                    })
            }),
        body('password', 'Please enter a password with only numbers and text and at least 5 characters')
            .isLength({ min: 4 })
            .trim()
            .isAlphanumeric(),
        body('confirmPassword')
            .trim()
            .custom((value, { req }) => {
                if (value !== req.body.password) {
                    throw new Error("Password and conform password have to match!")
                }
                return true;

            })
    ], authController.postSignup);

router.get("/reset", authController.getReset);

router.post("/reset", authController.postReset);

router.get("/reset/:token", authController.getNewPassword);

router.post("/new-password", authController.postNewPassword);

module.exports = router;
