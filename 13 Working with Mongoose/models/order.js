const mongoose = require("mongoose");
const Schema = mongoose.Schema;
const orderSchema = new Schema({
  user: {
    name: {
      type: String,
      required: true,
    },
    userId: {
      type: Schema.Types.ObjectId,
      ref: "User",
      required: true,
    },
  },
  products: [
    {
      quantity: {
        type: Number,
        required: true,
      },
      product: {
        type: Schema.Types.ObjectId,
        ref: "Prodcut",
        required: true,
      },
    },
  ],
});

module.exports = mongoose.model("Order", orderSchema);
