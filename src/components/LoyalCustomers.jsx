import { useState, useEffect } from "react";
import { api } from "../api";

export default function LoyalCustomers() {
  const [list, setList] = useState([]);

  useEffect(() => {
    api.get("/loyal-customers").then(res => setList(res.data));
  }, []);

  return (
    <div>
      <h2>Most Loyal Customers</h2>

      <table>
        <thead>
          <tr>
            <th>Client ID</th>
            <th>Full Name</th>
            <th>Total Revenue</th>
          </tr>
        </thead>
        <tbody>
          {list.map((c, idx) => (
            <tr key={idx}>
              <td>{c[0]}</td>
              <td>{c[1]}</td>
              <td>{c[2]} DH</td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}
