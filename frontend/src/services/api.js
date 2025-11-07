import axios from 'axios';
const BASE = process.env.REACT_APP_API_URL || 'http://localhost:8080/api';
const client = axios.create({ baseURL: BASE, timeout: 5000 });
const api = {
  async login({username, password}){
    try{
      const r = await client.post('/auth/login', {username, password});
      if(r.data?.ok && r.data.user){ localStorage.setItem('authUser', JSON.stringify(r.data.user)); return r.data.user; }
      throw new Error('Login failed');
    }catch(e){
      const users = JSON.parse(localStorage.getItem('users')||'[]');
      const u = users.find(x=> x.username===username && x.password===password);
      if(u){ localStorage.setItem('authUser', JSON.stringify(u)); return u; }
      throw e;
    }
  },
  async register({username, password, fullName, role}){
    try{
      const payload = {username, password, role};
      const r = await client.post('/auth/register', payload);
      if(r.data?.ok) return r.data.user;
      throw new Error('Register failed');
    }catch(e){
      const users = JSON.parse(localStorage.getItem('users')||'[]');
      const id = Date.now();
      const user = {id, username, password, fullName, role};
      users.push(user); localStorage.setItem('users', JSON.stringify(users)); localStorage.setItem('authUser', JSON.stringify(user));
      return user;
    }
  },
  async getEmployees(){ const r = await client.get('/employees'); return r.data; },
  async createEmployee(emp){ const r = await client.post('/employees', emp); return r.data; },
  async getAttendanceFor(empId){ const r = await client.get(`/attendance/employee/${empId}`); return r.data; },
  async checkIn(payload){ const r = await client.post('/attendance/checkin', payload); return r.data; },
  async checkOut(id){ const r = await client.post(`/attendance/checkout/${id}`); return r.data; },
  async submitLeave(payload){ const r = await client.post('/leaves', payload); return r.data; },
  async getMyLeaves(empId){ const r = await client.get(`/leaves/employee/${empId}`); return r.data; },
  async getPendingLeaves(){ const r = await client.get('/leaves/pending'); return r.data; },
  async approveLeave(id){ const r = await client.post(`/leaves/approve/${id}`); return r.data; },
  async rejectLeave(id){ const r = await client.post(`/leaves/reject/${id}`); return r.data; },
  async getHolidays(){ const r = await client.get('/admin/holidays'); return r.data; }
};
export default api;