import { useEffect, useState } from "react";

type Health = "checking" | "ok" | "unreachable";

export function App() {
  const [health, setHealth] = useState<Health>("checking");

  useEffect(() => {
    fetch("/api/health")
      .then((res) => setHealth(res.ok ? "ok" : "unreachable"))
      .catch(() => setHealth("unreachable"));
  }, []);

  return (
    <main>
      <h1>devtrain</h1>
      <p>API: {health}</p>
    </main>
  );
}
