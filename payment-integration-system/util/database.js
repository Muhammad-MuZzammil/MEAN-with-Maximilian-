
// const uri = "mongodb+srv://Muzzammil:aPassword!1@cluster0-xsex6.mongodb.net/test?retryWrites=true&w=majority";
// const client = new MongoClient(uri, { useNewUrlParser: true });
// client.connect(err => {
//   const collection = client.db("test").collection("devices");
//   // perform actions on the collection object
//   client.close();
// });

// const mongodb = require("mongodb");
// const MongoClient = mongodb.MongoClient;
// const mongoConnect = callback => {

//   MongoClient.connect("mongodb+srv://Muzzammil:samsung123@cluster0-xsex6.mongodb.net/test?retryWrites=true&w=majority",
//     { useNewUrlParser: true }
//   )
//     .then(client => {

//       console.log("Connected");
//        _db = client.db();
//       callback(client);
//     })
//     .catch(err => {
//       console.log("Not connected",err);
//       throw err;
//     });
// };

// const getDb = () => {
//   if (_db) {
//     return _db;
//   }
//   throw "No database found";
// };

// exports.mongoConnect = mongoConnect;
// exports.getDb = getDb;
