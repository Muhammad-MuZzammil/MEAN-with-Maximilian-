const fs = require('fs');

const deleteFile = (filePath) => {
    fs.unlink(filePath, (err) => { // unlink deletes the name and the file that is connected to the names or delete the file of this path.
        if (err) {
            throw (err)
        }
    })
}

exports.deleteFile = deleteFile;