import { useState } from 'react';
import {useNavigate} from 'react-router-dom'

function Register()
{
    const [email, setEmail] = useState("")
    const [password, setPassword] = useState("")
    const [error, setError] = useState("")
    const navigate = useNavigate()

    return(
        <div>
            <label>Email</label>
            <input
                type="email"
                value={email}
                onChange={(e)=>{
                    setEmail(e.target.value)
                }}
            /> 
            <label>Password</label>
            <input
                type="password"
                value={password}
                onChange={(e)=>{
                    setPassword(e.target.value)
                }}
            /> 
            <button
                onClick={async() =>{
                    try
                    {
                        setError("") 
                        if(!email || !password)
                        {
                            setError("No email or password entered")
                            return
                        }
                        const response = await fetch("http://localhost:8080/auth/register", {
                            credentials:"include",
                            method:"POST",
                            headers: {"Content-Type": "application/json"},
                            body: JSON.stringify({email, hashPassword:password})
                        })
                        if(response.ok)
                        {
                            navigate('/auth/login');
                        }
                        else
                        {
                            setError("Registration failed")
                        }
                    }
                    catch(error)
                    {
                        setError("Could not reach the server")
                    }
                }}
            >
                Register
            </button>
        </div>
    )
}
export default Register