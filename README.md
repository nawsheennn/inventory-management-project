# Inventory Management System 

Designing an inventory management system of a vinyl and CD shop that is
available for use by the shop’s admins and cashiers

Features and the Logic Behind Their Implementation:
The project consists of three packages: admin, cashier, and main.

---

# Admin package: 

Under here we have seven classes:
1. **Admin login window**: This is a simple GUI implementation where the admin has to
enter their password to access other features. This class uses file reading to check
whether the password that the admin inputs matches with any of the passwords stored in
the admin.txt file.
2. **Admin panel window**: A GUI window where the admin gets four options - add new
product to inventory, manage store, get inventory information, or log out.
3. **Add new product**: It takes information from the admin about the item that they want to
add to the inventory, and uses that info to do two things. Firstly, it calls the “addItem”
method from the Inventory class of the Main package. Secondly, it uses file writing to
append the new info into the corresponding text file. That is, let’s say the product the
admin inputs is a movie, then the info will be appended to the movie.txt file.
4. **Inventory information**: Here, the admin can choose one category among movies, music and
game, and all the information from the corresponding text file will be presented to them
using file reading.
5. **Manage my store**: A GUI window where admin gets three options - add product stock,
remove item from inventory, or go back to admin panel window.
6. **Add product stock**: It takes information from the admin about the item whose stock the
admin wants to update, and uses that info to do two things. Firstly, it calls the
“addProductStock” method from the Inventory class of the Main package. Secondly, it
uses file writing to update the new info into the corresponding text file. That is, let’s say
the product the admin inputs is a movie that already exists in the inventory in x amount,
and the admin inputs y as its new amount, then the info will be overwritten to the
movie.txt file to have y amount.
7. **Remove item**: It takes information from the admin about the item that they want to
remove from the inventory, and uses that info to do two things. Firstly, it calls the
“removeItem” method from the Inventory class of the Main package. Secondly, it uses
file writing to remove all info of the item from the corresponding text file. That is, let’s say
the product the admin inputs is a movie, then that movie’s info will be deleted from the
movie.txt file.
8. **Load all products**: This reads the info of each item from the pre-existing movie.txt,
music.tx and game.txt files and loads that info into the instance of an inventory.

---

# Cashier package: 

Under here we have six classes.
1. **Cashier login window**: This is just a simple GUI implementation where the cashier has to
enter their password to access other features. This class uses file reading to check
whether the password that the cashier inputs matches with any of the passwords stored
in the cashier.txt file.
2. **Admin panel window**: A GUI window where the cashier gets two options - create invoice,
or log out.
3. **Create invoice**: Admin panel window: A GUI window where the cashier gets three
options - add product to cart, remove product from cart, go to billing, or log out.
4. **Add product**: It takes information from the cashier about the item that they want to add to
cart, and uses that info to do two things. Firstly, it calls the “addProduct” method from the
Invoice class of the Main package. Secondly, it uses file writing to decrease the amount
of the product added by 1 from the corresponding text file. That is, let’s say the product
the cashier inputs is a movie, then the already existing info about the movie in the
movie.txt file will be updated to show its decremented amount.
5. **Remove product**: It takes information from the cashier about the item that they want to
remove from the cart, and uses that info to do two things. Firstly, it calls the
“removeProduct” method from the Invoice class of the Main package. Secondly, it uses
file writing to increase the amount of the product removed by 1 from the corresponding
text file. That is, let’s say the product the cashier inputs is a movie, then the already
existing info about the movie in the movie.txt file will be updated to show its incremented
amount.
6. **Go to billing**: A GUI window which calls the “getInvoice” method from the Invoice class of
the Main package to print out the information of the invoice.

---

# Main package: 

Under here we have eight classes (Product, Stockable product, Stockable, Inventory, Invoice, Game, Movie, Music) which have been written according to the UML diagram. This required the knowledge of classes and objects, inheritance, polymorphism, and abstraction.

We also have the Home class which is a simple GUI window to select whether the person operating the system is an admin or a cashier.

Finally, we have the App.java class which acts as the test driver. It contains the code for the
seven tasks that were assigned at last - creating an Inventory object, creating two Invoices and
printing their info, finding available games, finding cheapest music album, finding movies by
Ford Coppola, and printing the updated stocks of products that had been sold.
