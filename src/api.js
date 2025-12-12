import axios from "axios";

export const api = axios.create({
  baseURL: "http://localhost:8080/api/stats",// ← your Spring Boot API
});

