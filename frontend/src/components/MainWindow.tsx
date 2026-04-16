import React from "react";
import MapWindow from "./MapWindow";
import BarGraph from "./BarGraph";
import MonthlyForecastBoard from "./MonthlyForecastBoard";

const MainWindow: React.FC = () => {
  return(
    <div className="main-window">

      <header className="newspaper-header">
        <h1 className="headline">NYC SERVICE REQUESTS</h1>
        <h2 className="subtitle">By Team Mint</h2>
      </header>
      <div className="newspaper-contents">
        <section className="article">
          <p>Thousands of service requests flood the civic departments of New York City every single day. From noise complaints and sanitation issues to infrastructure repairs and safety concerns, the city’s 311 system acts as the primary bridge between residents and the services that keep the city running. But with such a high volume of reports arriving constantly, an important question remains: how many of these issues are actually getting resolved, and how efficiently are they being handled?</p>
          <p>Civic Operations Analysts work tirelessly to answer that question. However, their job often involves navigating massive datasets, sorting through thousands of individual requests, and attempting to identify patterns hidden within complex spreadsheets and fragmented information systems. The process can be time-consuming and difficult to interpret, leaving analysts with only a limited window into the full scope of the city’s service operations.</p>
          <p>Our project aims to remove much of that busywork and make the data easier to understand. By transforming raw 311 request data into a visual heatmap of New York City’s five boroughs, we provide an intuitive way to explore patterns in service requests. Users can filter by request type, location, and status, allowing analysts to quickly identify areas with high concentrations of issues or delayed responses.</p>
          <p>Instead of spending hours combing through raw data, analysts can focus on interpreting trends and making informed decisions. With clearer insights and faster access to meaningful information, they can return to the most important question at the heart of civic service: how can we better help New Yorkers?</p>
        </section>
        <div className="chart">
          <h2 style={{ marginBottom: '10px' }}>Total Civic Complaints by Type</h2>
          <BarGraph></BarGraph>
        </div>
      </div>

      <div className="lower-section">
        <div className="map-container">
          <MapWindow />
        </div>
        
        <div className="forecast-container">
          <MonthlyForecastBoard />
        </div>
      </div>

    </div>
  );
}

export default MainWindow;