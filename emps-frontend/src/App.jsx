import React from 'react'
import ListEmployee from './components/ListEmployee'
import HeaderComponent from './components/HeaderComponent'
import FooterComponent from './components/FooterComponent'
import './App.css'
import {BrowserRouter,Route,Routes} from 'react-router-dom'
import AddEmployee from './components/AddEmployee'
const App = () => {
  return (
    <>
    <BrowserRouter>
    <HeaderComponent/>
    <Routes>
    {/* http://localhost:3000 */}
      <Route path='/' element={<ListEmployee/>}></Route>
      {/* http://localhost:3000/employees */}
      <Route path='/employees' element={<ListEmployee/>}></Route>
      {/* http://localhost:3000/add-employee */}
      <Route path='/add-employee' element={<AddEmployee/>}></Route>
          {/* http://localhost:3000/edit-employee */}
          <Route path='/edit-employee/:id' element={<AddEmployee/>}></Route>
    </Routes>
    <FooterComponent/>
</BrowserRouter>
    </>
  )
}

export default App