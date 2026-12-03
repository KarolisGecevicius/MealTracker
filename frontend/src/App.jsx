import {BrowserRouter, Routes, Route, Navigate} from 'react-router-dom'
import './App.css'
import Layout from './layout/Layout.jsx'
import Login from './pages/Login.jsx'
import Register from './pages/Register.jsx'
import Home from "./pages/Home.jsx";
import Statistics from "./pages/Statistics.jsx";
import Calendar from "./pages/Calendar.jsx";

function App() {
  return (
    <BrowserRouter>
      {/*without navbar*/}
      <Routes>
        <Route path='/' element={<Navigate to='/auth/login' replace />} />
        <Route path='/auth/login' element={<Login />} />
        <Route path='/auth/register' element = {<Register/>}/>

        {/*with navbar*/}
        <Route element={<Layout />}>
          <Route path='/home' element = {<Home/>}/>
          <Route path='/statistics' element = {<Statistics/>}/>
          <Route path='/calendar' element ={<Calendar/>}/>
        </Route>
      </Routes>
    </BrowserRouter>
  )
}

export default App
