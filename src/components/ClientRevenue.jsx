import { useState } from "react";
import { api } from "../api";

export default function ClientRevenue() {
  const [clientId, setClientId] = useState("");
  const [rev, setRev] = useState(null);

  const loadRev = async () => {
    const res = await api.get(`/client/${clientId}/revenue`);
    setRev(res.data);
  };

  return (
    <div>
      <h2>Client Revenue</h2>

      <div style={{ marginBottom: "20px" }}>
        <input
          type="number"
          placeholder="Client ID"
          value={clientId}
          onChange={(e) => setClientId(e.target.value)}
        />
        <button onClick={loadRev}>Load</button>
      </div>

      {rev && (
        <div className="array-display">
          <div className="array-item"><strong>Client ID:</strong> {rev[0]}</div>
          <div className="array-item"><strong>Revenue:</strong> {rev[1]}</div>
          <div className="array-item"><strong>Currency:</strong> {rev[2]}</div>
        </div>
      )}
    </div>
  );
}
