import { useState } from "react";
import ClientStatistics from "./components/ClientStatistics";
import ClientDashboard from "./components/ClientDashboard";
import LoyalCustomers from "./components/LoyalCustomers";
import ClientRevenue from "./components/ClientRevenue";
import "./index.css"; // add our custom CSS

export default function App() {
  const [selected, setSelected] = useState(null);

  return (
    <div className="app-container">
      <h1 className="app-title">Client Analytics Dashboard</h1>

      <div className="button-group">
        <button onClick={() => setSelected("stats")}>Client Statistics</button>
        <button onClick={() => setSelected("dashboard")}>Client Dashboard</button>
        <button onClick={() => setSelected("loyal")}>Most Loyal Customers</button>
        <button onClick={() => setSelected("revenue")}>Client Revenue</button>
      </div>

      <div className="output-container">
        {selected === "stats" && <ClientStatistics />}
        {selected === "dashboard" && <ClientDashboard />}
        {selected === "loyal" && <LoyalCustomers />}
        {selected === "revenue" && <ClientRevenue />}
      </div>
    </div>
  );
}
