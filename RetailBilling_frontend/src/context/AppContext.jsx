import { createContext, useEffect, useState } from "react";
import { fetchCategories } from "../Service/CategoryService";
import { fetchItems } from "../Service/ItemService";

export const AppContext = createContext(null);

export const AppContextProvider = (props) => {
  const [categories, setCategories] = useState([]);
  const [itemsData, setItemsData] = useState([]);
  const [auth, setAuth] = useState({ token: null, role: null });
  const [cartItems, setCartItems] = useState([]);

  // ---------------- CART HANDLERS ----------------
  const addToCart = (item) => {
    const existingItem = cartItems.find((cartItem) => cartItem.name === item.name);
    if (existingItem) {
      setCartItems(
        cartItems.map((cartItem) =>
          cartItem.name === item.name
            ? { ...cartItem, quantity: cartItem.quantity + 1 }
            : cartItem
        )
      );
    } else {
      setCartItems([...cartItems, { ...item, quantity: 1 }]);
    }
  };

  const removeFromCart = (itemId) => {
    setCartItems(cartItems.filter((item) => item.itemId !== itemId));
  };

  const updateQuantity = (itemId, newQuantity) => {
    setCartItems(
      cartItems.map((item) =>
        item.itemId === itemId ? { ...item, quantity: newQuantity } : item
      )
    );
  };

  const clearCart = () => {
    setCartItems([]);
  };

  // ---------------- AUTH HANDLERS ----------------
  const setAuthData = (token, role) => {
    setAuth({ token, role });
    localStorage.setItem("token", token);
    localStorage.setItem("role", role);
  };

  // ---------------- LOAD AUTH ON PAGE REFRESH ----------------
  useEffect(() => {
    const token = localStorage.getItem("token");
    const role = localStorage.getItem("role");
    if (token && role) {
      setAuth({ token, role });
    }
  }, []);

  // ---------------- FETCH DATA WHEN LOGGED IN ----------------
  useEffect(() => {
    const loadData = async () => {
      if (!auth.token) return; // not logged in yet

      try {
        const categoryResponse = await fetchCategories();
        setCategories(categoryResponse.data);

        const itemResponse = await fetchItems();
        setItemsData(itemResponse.data);

      } catch (error) {
        console.error("Error fetching categories or items:", error);
      }
    };

    loadData();
  }, [auth.token]); // will run after login or refresh

  // ---------------- CONTEXT VALUE ----------------
  const contextValue = {
    categories,
    setCategories,
    itemsData,
    setItemsData,
    auth,
    setAuthData,
    addToCart,
    cartItems,
    removeFromCart,
    updateQuantity,
    clearCart,
  };

  return (
    <AppContext.Provider value={contextValue}>
      {props.children}
    </AppContext.Provider>
  );
};
