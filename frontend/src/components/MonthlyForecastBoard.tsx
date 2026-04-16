import React, { useState, useEffect } from 'react';
import { PieChart, Pie, Cell, Tooltip, Legend, ResponsiveContainer } from 'recharts';

export default function MonthlyForecastBoard() {
  // Setup State
  const [selectedMonth, setSelectedMonth] = useState(1);
  const [counts, setCounts] = useState({ totalCount: 0, openCount: 0, closedCount: 0, inprogressCount: 0 });
  const [topComplaint, setTopComplaint] = useState("");
  const [isLoading, setIsLoading] = useState(false);
  const [error, setError] = useState<string | null>(null);

  // Fetch Data when the month changes
  useEffect(() => {
    const fetchMonthlyData = async () => {
      setIsLoading(true);
      setError(null);

      try {
        const [countsResponse, complaintResponse] = await Promise.all([
          fetch(`/api/requests/report/count/month/${selectedMonth}`),
          fetch(`/api/requests/report/complaint/month/${selectedMonth}`)
        ]);

        if (!countsResponse.ok || !complaintResponse.ok) {
          throw new Error("Failed to fetch data from backend");
        }

        const countsData = await countsResponse.json();
        const complaintData = await complaintResponse.text();

        // Update State with backend data
        setCounts(countsData);
        setTopComplaint(complaintData);

      } catch (err) {
        setError(err instanceof Error ? err.message : "An unknown error occurred");
      } finally {
        setIsLoading(false);
      }
    };

    fetchMonthlyData();
  }, [selectedMonth]);

  // Define chart variables cleanly outside the return block
  const chartData = [
    { name: 'Closed', value: counts.closedCount },
    { name: 'In Progress', value: counts.inprogressCount },
    { name: 'Open', value: counts.openCount }
  ];
  
  const COLORS = ['#56af4c', '#ff7707', '#F44336'];

  // Render the UI
  return (
    <div className="monthly-dashboard" style={{ display: 'flex', flexDirection: 'column' }}>
      
      {/* Month Selector */}
      <div style={{ marginBottom: '1rem' }}>
        <select onChange={(e) => setSelectedMonth(Number(e.target.value))} value={selectedMonth}>
          <option value="1">January</option>
          <option value="2">February</option>
          <option value="3">March</option>
          <option value="4">April</option>
          <option value="5">May</option>
          <option value="6">June</option>
          <option value="7">July</option>
          <option value="8">August</option>
          <option value="9">September</option>
          <option value="10">October</option>
          <option value="11">November</option>
          <option value="12">December</option>
        </select>
      </div>

      <div style={{ minHeight: '450px', display: 'flex', flexDirection: 'column' }}>
        
        {isLoading && (
          <div style={{ flex: 1, display: 'flex', alignItems: 'center', justifyContent: 'center' }}>
            <p>Loading data...</p>
          </div>
        )}

        {error && (
          <div style={{ flex: 1, display: 'flex', alignItems: 'center', justifyContent: 'center' }}>
            <p className="error text-red-500">{error}</p>
          </div>
        )}

        {!isLoading && !error && (
          <div className="dashboard-content">
            <h2>Top Issue: {topComplaint}</h2>
            
            <div className="kpi-cards" style={{ display: 'flex', gap: '1rem' }}>
              <div className="card">Total: {counts.totalCount}</div>
              <div className="card">Closed: {counts.closedCount}</div>
              <div className="card">In Progress: {counts.inprogressCount}</div>
              <div className="card">Open: {counts.openCount}</div>
            </div>

            {/* The Chart Component */}
            <div style={{ width: '100%', height: 300, marginTop: '2rem' }}>
              <ResponsiveContainer>
                <PieChart>
                  <Pie
                    data={chartData}
                    cx="50%"
                    cy="50%"
                    innerRadius={60}
                    outerRadius={100}
                    paddingAngle={2}
                    dataKey="value"
                  >
                    {chartData.map((entry, index) => (
                      <Cell key={`cell-${index}`} fill={COLORS[index % COLORS.length]} />
                    ))}
                  </Pie>
                  <Tooltip />
                  <Legend verticalAlign="bottom" height={36}/>
                </PieChart>
              </ResponsiveContainer>
            </div>
          </div>
        )}
      </div>
    </div>
  );
}