import { useState } from "react";
import { api } from "../api";

export default function ClientStatistics() {
  const [clientId, setClientId] = useState("");
  const [data, setData] = useState(null);

  const fetchStats = async () => {
    if (!clientId) return;
    const res = await api.get(`/client/${clientId}`);
    setData(res.data);
  };

  if (!data) {
    return (
      <div>
        <h2>Client Statistics</h2>

        <input
          type="number"
          placeholder="Client ID"
          value={clientId}
          onChange={(e) => setClientId(e.target.value)}
        />
        <button onClick={fetchStats}>Load</button>
      </div>
    );
  }

  // DATA STRUCTURE FROM BACKEND ARRAY
  const totalRevenue = data[0];
  const outstanding = data[1];
  const paidInvoices = data[2];
  const unpaidInvoices = data[3];
  const topProducts = data[4];

  return (
    <div>
      <h2>Client Statistics</h2>

      <div style={{ marginBottom: 15 }}>
        <input
          type="number"
          placeholder="Client ID"
          value={clientId}
          onChange={(e) => setClientId(e.target.value)}
        />
        <button onClick={fetchStats}>Load</button>
      </div>

      {/* MAIN METRICS */}
      <div className="stats-summary">
        <div className="summary-card metric-card">
          <div className="metric-value">{totalRevenue} DH</div>
          <div className="metric-label">Total Revenue</div>
        </div>

        <div className="summary-card metric-card">
          <div className="metric-value">{outstanding} DH</div>
          <div className="metric-label">Outstanding Payments</div>
        </div>
      </div>

      {/* PAID INVOICES */}
      <h3>Paid Invoices</h3>
      <table className="styled-table">
        <thead>
          <tr>
            <th>Invoice Number</th>
            <th>Total</th>
            <th>Paid</th>
            <th>Unpaid</th>
          </tr>
        </thead>
        <tbody>
          {paidInvoices.map((inv, i) => (
            <tr key={i}>
              <td>{inv[0]}</td>
              <td>{inv[1]}</td>
              <td>{inv[2]}</td>
              <td>{inv[3]}</td>
            </tr>
          ))}
        </tbody>
      </table>

      {/* UNPAID INVOICES */}
      <h3>Unpaid Invoices</h3>
      <table className="styled-table">
        <thead>
          <tr>
            <th>Invoice Number</th>
            <th>Total</th>
            <th>Paid</th>
            <th>Unpaid</th>
          </tr>
        </thead>
        <tbody>
          {unpaidInvoices.map((inv, i) => (
            <tr key={i}>
              <td>{inv[0]}</td>
              <td>{inv[1]}</td>
              <td>{inv[2]}</td>
              <td>{inv[3]}</td>
            </tr>
          ))}
        </tbody>
      </table>

      {/* TOP PRODUCTS */}
      <h3>Top Products</h3>
      <table className="styled-table">
        <thead>
          <tr>
            <th>Product</th>
            <th>Total Bought</th>
          </tr>
        </thead>
        <tbody>
          {topProducts.map((p, i) => (
            <tr key={i}>
              <td>{p[0]}</td>
              <td>{p[1]}</td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}
