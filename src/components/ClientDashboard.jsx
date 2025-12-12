import { useState } from "react";
import { api } from "../api";

export default function ClientDashboard() {
  const [clientId, setClientId] = useState("");
  const [dashboard, setDashboard] = useState(null);

  const loadDashboard = async () => {
    if (!clientId) return;

    const res = await api.get(`/client/${clientId}/dashboard`);
    setDashboard(res.data);   // <-- now an array
  };

  return (
    <div>
      <h2>Client Dashboard</h2>

      <div style={{ marginBottom: 15 }}>
        <input
          type="number"
          placeholder="Client ID"
          value={clientId}
          onChange={(e) => setClientId(e.target.value)}
        />
        <button onClick={loadDashboard}>Load</button>
      </div>

      {/* Display array cleanly */}
      {Array.isArray(dashboard) && (
        <div className="array-display">
          <ul>
            {dashboard.map((item, index) => (
              <li key={index} style={{ marginBottom: 8 }}>
                {item}
              </li>
            ))}
          </ul>
        </div>
      )}
    </div>
  );
}
