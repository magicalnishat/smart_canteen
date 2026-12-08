
// Load saved cart items
let cart = JSON.parse(localStorage.getItem("canteenCart")) || [];


// Save cart in browser storage
function saveCart() {
    localStorage.setItem("canteenCart", JSON.stringify(cart));
}


// Add food item to cart
function addToCart(name, price) {

    const existingItem = cart.find(item => item.name === name);

    if (existingItem) {
        existingItem.quantity += 1;
    } else {
        cart.push({
            name: name,
            price: price,
            quantity: 1
        });
    }

    saveCart();
    updateCartCount();

    alert(name + " added to your cart!");
}


// Update cart count
function updateCartCount() {

    const count = document.getElementById("cart-count");

    if (count) {
        count.textContent = cart.reduce(
            (total, item) => total + item.quantity, 0
        );
    }
}


// Display cart items
function displayCart() {

    const cartContainer = document.getElementById("cart-items");
    const totalElement = document.getElementById("cart-total");

    if (!cartContainer || !totalElement) return;

    if (cart.length === 0) {
        cartContainer.innerHTML = "<p>Your cart is currently empty.</p>";
        totalElement.textContent = "0";
        return;
    }

    let total = 0;

    cartContainer.innerHTML = "";

    cart.forEach((item, index) => {

        const itemTotal = item.price * item.quantity;

        total += itemTotal;

        cartContainer.innerHTML += `
            <div class="food-card"
                style="padding: 20px; margin-bottom: 15px;">

                <h3>${item.name}</h3>

                <p>Price: ₹${item.price}</p>

                <p>Quantity: ${item.quantity}</p>

                <p>Subtotal: ₹${itemTotal}</p>

                <button class="btn"
                    onclick="changeQuantity(${index}, 1)">
                    +
                </button>

                <button class="btn"
                    onclick="changeQuantity(${index}, -1)">
                    -
                </button>

                <button class="btn"
                    onclick="removeItem(${index})">
                    Remove
                </button>

            </div>
        `;
    });

    totalElement.textContent = total;
}


// Increase or decrease quantity
function changeQuantity(index, change) {

    cart[index].quantity += change;

    if (cart[index].quantity <= 0) {
        cart.splice(index, 1);
    }

    saveCart();
    displayCart();
    updateCartCount();
}


// Remove item from cart
function removeItem(index) {

    cart.splice(index, 1);

    saveCart();
    displayCart();
    updateCartCount();
}


// Checkout with pickup time
function checkout() {

    if (cart.length === 0) {
        alert("Your cart is empty!");
        return;
    }

    const pickupElement = document.getElementById("pickup-time");

    if (!pickupElement || !pickupElement.value) {
        alert("Please select a pickup time!");
        return;
    }

    const pickupTime = pickupElement.value;

    const total = cart.reduce(
        (sum, item) => sum + item.price * item.quantity, 0
    );

    alert(
        "Demo Order Placed Successfully!\n\n" +
        "Total Amount: ₹" + total + "\n" +
        "Pickup Time: " + pickupTime
    );

    cart = [];

    saveCart();
    displayCart();
    updateCartCount();

    pickupElement.value = "";
}


// Search food items
function searchFood() {

    const searchInput = document.getElementById("food-search");

    if (!searchInput) return;

    const searchValue = searchInput.value.toLowerCase();

    document.querySelectorAll(".food-card").forEach(card => {

        const foodName = card.dataset.name.toLowerCase();

        card.style.display = foodName.includes(searchValue)
            ? "block"
            : "none";
    });
}


// Login demonstration
function loginUser(event) {

    event.preventDefault();

    const username = document.getElementById("username").value.trim();

    const message = document.getElementById("login-message");

    if (username === "") {
        message.textContent = "Please enter your username.";
        return;
    }

    localStorage.setItem("canteenUser", username);

    message.textContent =
        "Welcome, " + username + "! Demo login successful.";

    message.style.color = "#286044";
}


// Initialize page
document.addEventListener("DOMContentLoaded", () => {

    updateCartCount();

    displayCart();

});
