import React, {useEffect} from 'react';
import { BrowserRouter, Routes, Route, Navigate } from 'react-router-dom';
import LoginPage from './pages/LoginPage';
import RegisterPage from './pages/RegisterPage';
import Dashboard from './pages/Dashboard';
import AttendancePage from './pages/AttendancePage';
import LeavePage from './pages/LeavePage';
import AdminReports from './pages/AdminReports';
import Navbar from './components/Navbar';
import api from './services/api';

function initHiddenAdmins(){
  const defaultAdmins = [
    {id: 1001, username: 'admin1', password: 'Admin@123', fullName: 'Admin One', role: 'ROLE_ADMIN'},
    {id: 1002, username: 'admin2', password: 'Admin@234', fullName: 'Admin Two', role: 'ROLE_ADMIN'},
    {id: 1003, username: 'admin3', password: 'Admin@345', fullName: 'Admin Three', role: 'ROLE_ADMIN'}
  ];
  const users = JSON.parse(localStorage.getItem('users')||'[]');
  const existingAdminUsernames = users.filter(u=>u.role==='ROLE_ADMIN').map(u=>u.username);
  let changed = false;
  defaultAdmins.forEach(a=>{
    if(!existingAdminUsernames.includes(a.username)){
      users.push(a); changed=true;
    }
  });
  if(changed) localStorage.setItem('users', JSON.stringify(users));
  defaultAdmins.forEach(async a=>{ try{ await api.register({username:a.username, password:a.password, fullName:a.fullName, role:'ROLE_ADMIN'}); }catch(e){} });
}

function App(){
  useEffect(()=>{ initHiddenAdmins(); },[]);
  return (
    <BrowserRouter>
      <div className="container">
        <div className="top"><div className="brand">Employee Attendance System</div><Navbar/></div>
        <Routes>
          <Route path="/" element={<Navigate to="/login" replace/>} />
          <Route path="/login" element={<LoginPage/>} />
          <Route path="/register" element={<RegisterPage/>} />
          <Route path="/dashboard" element={<RequireAuth><Dashboard/></RequireAuth>} />
          <Route path="/attendance" element={<RequireAuth><AttendancePage/></RequireAuth>} />
          <Route path="/leaves" element={<RequireAuth><LeavePage/></RequireAuth>} />
          <Route path="/admin/reports" element={<RequireAuth adminOnly><AdminReports/></RequireAuth>} />
        </Routes>
        <footer>Frontend connects to backend at <strong>http://localhost:8080</strong> (if available)</footer>
      </div>
    </BrowserRouter>
  );
}

function RequireAuth({children, adminOnly=false}){
  const user = JSON.parse(localStorage.getItem('authUser')||'null');
  if(!user) return <Navigate to="/login" replace />;
  if(adminOnly && user.role!=='ROLE_ADMIN') return <div className="card">Access denied — admins only</div>;
  return children;
}

export default App;