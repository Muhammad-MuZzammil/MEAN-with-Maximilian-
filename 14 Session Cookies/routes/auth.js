const express = require("express");
const router = express.Router();

const authController = require("../controllers/auth.js");

router.get("/login", authController.getLogin);

module.exports = router;
