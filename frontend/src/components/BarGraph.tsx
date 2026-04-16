import React, { useEffect, useMemo, useState } from "react";
import { 
  BarChart, 
  Bar, 
  XAxis, 
  YAxis, 
  CartesianGrid, 
  Tooltip, 
  Legend, 
  ResponsiveContainer 
} from 'recharts';

type Complaint = {
  complaint: string;
  count: number;
}

const BarGraph: React.FC = () => {

    const [complaints, setComplaints] = useState<Complaint[]>([]);
    const [loading, setLoading] = useState(true);
    
    // Fetch Complaint count 
    useEffect(() => {
    fetch("/api/requests/count/complaints")
        .then((res) => {
        if (!res.ok) throw new Error("Failed to fetch complaints");
        return res.json();
        })
        .then((data: Record<string, number>) => {
        const formattedComplaints: Complaint[] = Object.entries(data).map(
            ([complaintName, countValue]) => ({
            complaint: complaintName,
            count: countValue,
            })
        );

        const validComplaint = formattedComplaints.filter(
            (c) => 
                c.complaint != null && 
                c.count != null && 
                !Number.isNaN(c.count) &&
                c.complaint.toLowerCase() !== "other" // <-- Add this line!
        );
        
        setComplaints(validComplaint);
        setLoading(false);
        })
        .catch((err) => {
        console.error("Error counting complaints:", err);
        setLoading(false);
        });
    }, []);

// Show a fallback UI while the data is fetching
    if (loading) {
        return <div style={{ textAlign: 'center', padding: '20px' }}>Loading chart data...</div>;
    }

    // Handle the case where the API returns an empty object
    if (complaints.length === 0) {
        return <div style={{ textAlign: 'center', padding: '20px' }}>No complaint data available.</div>;
    }

    // Render the chart
    return (

        <div style={{ width: '100%', flex: 1, minHeight: 0, overflow: 'hidden' }}>        
            <ResponsiveContainer>
                <BarChart
                    data={complaints} 
                    margin={{ top: 20, right: 30, left: 20, bottom: 100 }} 
                >
                    
                    <CartesianGrid strokeDasharray="3 3" />
                    
                    <XAxis 
                        dataKey="complaint" 
                        angle={-45} 
                        textAnchor="end" 
                        interval={0} 
                        tickFormatter={(value) => 
                            value.length > 15 ? `${value.substring(0, 15)}...` : value
                        }
                    /> 
                    
                    <YAxis />
                    <Tooltip cursor={{ fill: '#D2C8AD' }} />
                    
                    <Bar dataKey="count" fill="#BE9050" name="Number of Complaints" radius={[4, 4, 0, 0]} />
                </BarChart>
            </ResponsiveContainer>
        </div>
    );
};

export default BarGraph;