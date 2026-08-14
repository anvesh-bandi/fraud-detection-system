import React, { useState, useEffect } from 'react';
import { PieChart, Pie, Cell, BarChart, Bar, XAxis, YAxis, Tooltip, Legend, ResponsiveContainer } from 'recharts';
import axios from 'axios';
import './App.css';

const API_URL = 'http://localhost:8081/api/v1/transactions';

const COLORS = {
  APPROVED: '#00C49F',
  FLAGGED: '#FFBB28',
  BLOCKED: '#FF4444',
  PENDING: '#8884d8'
};

function App() {
  const [transactions, setTransactions] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetchTransactions();
    const interval = setInterval(fetchTransactions, 5000);
    return () => clearInterval(interval);
  }, []);

  const fetchTransactions = async () => {
    try {
      const res = await axios.get(API_URL);
      setTransactions(res.data);
      setLoading(false);
    } catch (err) {
      console.error('Error fetching transactions:', err);
      setLoading(false);
    }
  };

  const statusCounts = transactions.reduce((acc, t) => {
    acc[t.status] = (acc[t.status] || 0) + 1;
    return acc;
  }, {});

  const pieData = Object.entries(statusCounts).map(([name, value]) => ({ name, value }));

  const categoryData = transactions.reduce((acc, t) => {
    const existing = acc.find(a => a.category === t.merchantCategory);
    if (existing) existing.count++;
    else acc.push({ category: t.merchantCategory, count: 1 });
    return acc;
  }, []);

  const totalAmount = transactions.reduce((sum, t) => sum + t.amount, 0);

  return (
    <div style={{ backgroundColor: '#0f172a', minHeight: '100vh', color: 'white', fontFamily: 'Arial, sans-serif', padding: '20px' }}>

      {/* Header */}
      <div style={{ textAlign: 'center', marginBottom: '30px' }}>
        <h1 style={{ color: '#60a5fa', fontSize: '28px' }}>🛡️ Real-Time Fraud Detection Dashboard</h1>
        <p style={{ color: '#94a3b8' }}>Live transaction monitoring system</p>
      </div>

      {/* Stats Cards */}
      <div style={{ display: 'flex', gap: '20px', marginBottom: '30px', justifyContent: 'center' }}>
        {[
          { label: 'Total Transactions', value: transactions.length, color: '#60a5fa' },
          { label: 'Total Amount', value: `$${totalAmount.toFixed(2)}`, color: '#34d399' },
          { label: 'Flagged', value: statusCounts['FLAGGED'] || 0, color: '#fbbf24' },
          { label: 'Blocked', value: statusCounts['BLOCKED'] || 0, color: '#f87171' },
        ].map((card, i) => (
          <div key={i} style={{ backgroundColor: '#1e293b', padding: '20px', borderRadius: '10px', textAlign: 'center', minWidth: '150px' }}>
            <div style={{ fontSize: '28px', fontWeight: 'bold', color: card.color }}>{card.value}</div>
            <div style={{ color: '#94a3b8', fontSize: '14px' }}>{card.label}</div>
          </div>
        ))}
      </div>

      {/* Charts */}
      <div style={{ display: 'flex', gap: '20px', marginBottom: '30px' }}>

        {/* Pie Chart */}
        <div style={{ backgroundColor: '#1e293b', padding: '20px', borderRadius: '10px', flex: 1 }}>
          <h3 style={{ color: '#94a3b8', marginBottom: '15px' }}>Transaction Status</h3>
          <ResponsiveContainer width="100%" height={250}>
            <PieChart>
              <Pie data={pieData} cx="50%" cy="50%" outerRadius={80} dataKey="value" label={({ name, value }) => `${name}: ${value}`}>
                {pieData.map((entry, index) => (
                  <Cell key={index} fill={COLORS[entry.name] || '#8884d8'} />
                ))}
              </Pie>
              <Tooltip />
            </PieChart>
          </ResponsiveContainer>
        </div>

        {/* Bar Chart */}
        <div style={{ backgroundColor: '#1e293b', padding: '20px', borderRadius: '10px', flex: 1 }}>
          <h3 style={{ color: '#94a3b8', marginBottom: '15px' }}>Transactions by Category</h3>
          <ResponsiveContainer width="100%" height={250}>
            <BarChart data={categoryData}>
              <XAxis dataKey="category" stroke="#94a3b8" />
              <YAxis stroke="#94a3b8" />
              <Tooltip />
              <Bar dataKey="count" fill="#60a5fa" />
            </BarChart>
          </ResponsiveContainer>
        </div>
      </div>

      {/* Transactions Table */}
      <div style={{ backgroundColor: '#1e293b', padding: '20px', borderRadius: '10px' }}>
        <h3 style={{ color: '#94a3b8', marginBottom: '15px' }}>Recent Transactions</h3>
        {loading ? <p>Loading...</p> : (
          <table style={{ width: '100%', borderCollapse: 'collapse' }}>
            <thead>
              <tr style={{ borderBottom: '1px solid #334155' }}>
                {['ID', 'Merchant', 'Category', 'Amount', 'Location', 'Status', 'Time'].map(h => (
                  <th key={h} style={{ padding: '10px', textAlign: 'left', color: '#60a5fa' }}>{h}</th>
                ))}
              </tr>
            </thead>
            <tbody>
              {transactions.slice().reverse().map(t => (
                <tr key={t.id} style={{ borderBottom: '1px solid #1e293b' }}>
                  <td style={{ padding: '10px', color: '#94a3b8', fontSize: '12px' }}>{t.id.substring(0, 8)}...</td>
                  <td style={{ padding: '10px' }}>{t.merchantName}</td>
                  <td style={{ padding: '10px', color: '#94a3b8' }}>{t.merchantCategory}</td>
                  <td style={{ padding: '10px', color: '#34d399' }}>${t.amount}</td>
                  <td style={{ padding: '10px', color: '#94a3b8' }}>{t.location}</td>
                  <td style={{ padding: '10px' }}>
                    <span style={{ backgroundColor: COLORS[t.status] || '#8884d8', padding: '3px 8px', borderRadius: '4px', fontSize: '12px', color: 'white' }}>
                      {t.status}
                    </span>
                  </td>
                  <td style={{ padding: '10px', color: '#94a3b8', fontSize: '12px' }}>{new Date(t.timestamp).toLocaleTimeString()}</td>
                </tr>
              ))}
            </tbody>
          </table>
        )}
      </div>
    </div>
  );
}

export default App;