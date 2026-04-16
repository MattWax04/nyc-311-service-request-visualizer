import React, { useEffect, useMemo, useState } from "react";
import "leaflet/dist/leaflet.css";
import { MapContainer, TileLayer, GeoJSON, useMap } from "react-leaflet";
import type { LatLngBoundsExpression, Layer, FeatureGroup } from "leaflet";
import { HeatmapLayer } from "react-leaflet-heatmap-layer-v3";

const nycBounds: LatLngBoundsExpression = [
  [40.4774, -74.2591],
  [40.9176, -73.7004],
];

const mapboxToken = process.env.REACT_APP_MAPBOX_TOKEN;
const mapboxStyleUrl = `https://api.mapbox.com/styles/v1/mapbox/cjpn02blt2cw32sqrt9r8e5c3/tiles/256/{z}/{x}/{y}?access_token=${mapboxToken}`;

type Request = {
  id: number;
  latitude: number;
  longitude: number;
  zipcode?: number;
  problemDetail?: string;
  problemStatus?: string;
};

const MapEvents: React.FC = () => {
  const map = useMap();

  useEffect(() => {
    const handleDragStart = () => {
      // Safely loop through all layers and close any open tooltips
      map.eachLayer((layer: any) => {
        if (layer.closeTooltip) {
          layer.closeTooltip();
        }
      });
    };

    map.on("dragstart", handleDragStart);

    return () => {
      map.off("dragstart", handleDragStart);
    };
  }, [map]);

  return null;
};

const MapWindow: React.FC = () => {
  const [requests, setRequests] = useState<Request[]>([]);
  const [loading, setLoading] = useState(true);
  const [zipGeoJSON, setZipGeoJSON] = useState<any>(null);

  // Fetch Requests 
  useEffect(() => {
    fetch("/api/requests/all")
      .then((res) => res.json())
      .then((data: Request[]) => {
        const validRequests = data.filter(
          (r) => r.latitude != null && r.longitude != null && !Number.isNaN(r.latitude)
        );
        setRequests(validRequests);
        setLoading(false);
      })
      .catch((err) => {
        console.error("Error fetching requests:", err);
        setLoading(false);
      });
  }, []);

  // Fetch ZIP Code Boundaries 
  useEffect(() => {
    fetch("/nyc-zip-codes.geojson") 
      .then((res) => res.json())
      .then((data) => setZipGeoJSON(data))
      .catch((err) => console.error("Error fetching GeoJSON:", err));
  }, []);

  // Pre-calculate ZIP code stats 
  const zipStats = useMemo(() => {
    const stats: Record<string, any> = {};

    requests.forEach((req: any) => { // Temporarily use 'any' to avoid strict type errors here
      if (!req.zipcode) return; 
      const zip = req.zipcode.toString();

      if (!stats[zip]) {
        stats[zip] = { total: 0, open: 0, closed: 0, categories: {} };
      }

      // Increment Total
      stats[zip].total += 1;

      // Grab the status and category, checking BOTH camelCase and snake_case
      // Then use .trim() to wipe out any invisible \r or spaces!
      const rawStatus = req.problemStatus || req.problem_status || "";
      const cleanStatus = rawStatus.trim();

      const rawCategory = req.problemDetail || req.problem_detail || "";
      const cleanCategory = rawCategory.trim();

      // Increment Status using the CLEANED text
      if (cleanStatus === "Open" || cleanStatus === "In Progress") {
        stats[zip].open += 1;
      } else if (cleanStatus === "Closed") {
        stats[zip].closed += 1;
      }

      // Count Categories
      if (cleanCategory) {
        stats[zip].categories[cleanCategory] = (stats[zip].categories[cleanCategory] || 0) + 1;
      }
    });

    // Figure out the "Top Category" for each ZIP code
    for (const zip in stats) {
      let topCat = "N/A";
      let maxCount = 0;
      for (const [cat, count] of Object.entries(stats[zip].categories)) {
        if ((count as number) > maxCount) {
          maxCount = count as number;
          topCat = cat;
        }
      }
      stats[zip].topCategory = topCat;
    }

    return stats;
  }, [requests]);
  
  const heatmapPoints = useMemo(() => requests, [requests]);

  // Handle Hover Events Native to Leaflet
  const onEachZipcode = (feature: any, layer: Layer) => {
    const zip = feature.properties.postalCode;
    
    // Bind a native Leaflet tooltip to the layer when it is created.
    // This tooltip will automatically handle mouse enter/move/leave without triggering React re-renders.
    layer.bindTooltip("", {
        sticky: true, // Makes the tooltip follow the mouse
        className: "custom-leaflet-tooltip", // You can style this in your CSS
        direction: 'auto'
    });

    layer.on({
      mouseover: (e) => {
        if (!zip) return;

        const data = zipStats[zip] || {
          total: 0,
          open: 0,
          closed: 0,
          topCategory: "None",
        };

        // Construct the HTML string for the tooltip content
        const tooltipContent = `
          <div style="padding: 5px;">
            <h4 style="margin: 0 0 5px 0;">ZIP Code: ${zip}</h4>
            <p style="margin: 0;"><strong>Total Complaints:</strong> ${data.total}</p>
            <p style="margin: 0;"><strong>Top Category:</strong> ${data.topCategory}</p>
            <p style="margin: 0;"><strong>Status:</strong> ${data.open} Open / ${data.closed} Closed</p>
          </div>
        `;

        // Update the tooltip content and open it
        const boundLayer = e.target as FeatureGroup;
        boundLayer.setTooltipContent(tooltipContent);
      }
    });
  };

  return (
    <div style={{ position: "relative" }}>
      {loading && <p>Loading map data...</p>}

      <MapContainer
        center={[40.7128, -74.006]}
        zoom={11}
        minZoom={10}
        maxZoom={16}
        maxBounds={nycBounds}
        style={{ height: "600px", width: "100%" }}
        preferCanvas={true}
      >
        <MapEvents></MapEvents>
        <TileLayer
          url={mapboxStyleUrl}
          tileSize={256}
          detectRetina={true}
        />
        
        <HeatmapLayer
          points={heatmapPoints}
          longitudeExtractor={(point: Request) => point.longitude}
          latitudeExtractor={(point: Request) => point.latitude}
          intensityExtractor={() => 1}
          radius={20}
          blur={15}
          max={1.0}
          gradient={{
            0.1: "rgba(240,0,0,0.1)",
            0.2: "rgba(240,0,0,0.2)",
            0.3: "rgba(240,0,0,0.3)",
            0.4: "rgba(240,0,0,0.4)",
            0.5: "rgba(240,0,0,0.5)",
            0.6: "rgba(240,0,0,0.6)",
            0.7: "rgba(240,0,0,0.7)",
            0.8: "rgba(240,0,0,0.8)",
            0.9: "rgba(255, 0, 0, 0.9)",
            1.0: "rgba(255,0,0,1)"
          }}
          fitBoundsOnLoad={false}
          fitBoundsOnUpdate={false}
        />

        {!loading && zipGeoJSON && (
          <GeoJSON 
            key="zip-boundaries"
            data={zipGeoJSON} 
            onEachFeature={onEachZipcode} 
            style={{ color: "transparent", weight: 1, fillColor: "transparent" }}
          />
        )}
      </MapContainer>
    </div>
  );
};

export default MapWindow;
