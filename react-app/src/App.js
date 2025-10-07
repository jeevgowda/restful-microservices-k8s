import React, { useState, useEffect } from 'react';
import axios from 'axios';
import './App.css';

// In production the app will be served by NGINX inside the cluster. The
// nginx config proxies any /api requests to the spring-service. When
// running locally (development) we call the backend on localhost:8080.
const API_BASE_URL = process.env.NODE_ENV === 'production'
  ? '' // use relative paths so NGINX can proxy /api to the backend
  : 'http://localhost:8080';

function App() {
  const [excuses, setExcuses] = useState([]);
  const [newExcuseText, setNewExcuseText] = useState('');
  const [editingId, setEditingId] = useState(null);
  const [editingText, setEditingText] = useState('');

  useEffect(() => {
    fetchExcuses();
  }, []);

  const fetchExcuses = async () => {
    try {
      console.log('Fetching excuses from:', `${API_BASE_URL}/api/excuses`);
      const response = await axios.get(`${API_BASE_URL}/api/excuses`);
      console.log('Received excuses:', response.data);
      setExcuses(response.data);
    } catch (error) {
      console.error('Error fetching excuses:', error);
      console.error('Error details:', error.response || error.message);
    }
  };

  const createExcuse = async () => {
    if (!newExcuseText.trim()) return;
    try {
      const response = await axios.post(`${API_BASE_URL}/api/excuses`, { text: newExcuseText });
      setExcuses([...excuses, response.data]);
      setNewExcuseText('');
    } catch (error) {
      console.error('Error creating excuse:', error);
    }
  };

  const updateExcuse = async (id) => {
    if (!editingText.trim()) return;
    try {
      const response = await axios.put(`${API_BASE_URL}/api/excuses/${id}`, { text: editingText });
      setExcuses(excuses.map(excuse => excuse.id === id ? response.data : excuse));
      setEditingId(null);
      setEditingText('');
    } catch (error) {
      console.error('Error updating excuse:', error);
    }
  };

  const deleteExcuse = async (id) => {
    try {
      await axios.delete(`${API_BASE_URL}/api/excuses/${id}`);
      setExcuses(excuses.filter(excuse => excuse.id !== id));
    } catch (error) {
      console.error('Error deleting excuse:', error);
    }
  };

  const startEdit = (excuse) => {
    setEditingId(excuse.id);
    setEditingText(excuse.text);
  };

  const cancelEdit = () => {
    setEditingId(null);
    setEditingText('');
  };

  return (
    <div className="App">
      <header className="App-header">
        <h1>Excuse Manager</h1>
        <p>A CRUD interface for managing funny excuses</p>
      </header>

      <main className="container">
        <div className="form-section">
          <h2>Add New Excuse</h2>
          <div className="form-group">
            <input
              type="text"
              value={newExcuseText}
              onChange={(e) => setNewExcuseText(e.target.value)}
              placeholder="Enter your excuse (e.g., My dog ate my homework)"
              className="form-input"
            />
            <button onClick={createExcuse} className="btn btn-primary">Add Excuse</button>
          </div>
        </div>

        <div className="list-section">
          <h2>All Excuses</h2>
          {excuses.length === 0 ? (
            <p>No excuses found. Add your first one!</p>
          ) : (
            <ul className="excuse-list">
              {excuses.map((excuse) => (
                <li key={excuse.id} className="excuse-item">
                  {editingId === excuse.id ? (
                    <div className="edit-form">
                      <input
                        type="text"
                        value={editingText}
                        onChange={(e) => setEditingText(e.target.value)}
                        className="form-input"
                      />
                      <button onClick={() => updateExcuse(excuse.id)} className="btn btn-success">Save</button>
                      <button onClick={cancelEdit} className="btn btn-secondary">Cancel</button>
                    </div>
                  ) : (
                    <div className="excuse-content">
                      <span>{excuse.text}</span>
                      <div className="buttons">
                        <button onClick={() => startEdit(excuse)} className="btn btn-warning">Edit</button>
                        <button onClick={() => deleteExcuse(excuse.id)} className="btn btn-danger">Delete</button>
                      </div>
                    </div>
                  )}
                </li>
              ))}
            </ul>
          )}
        </div>
      </main>
    </div>
  );
}

export default App;
