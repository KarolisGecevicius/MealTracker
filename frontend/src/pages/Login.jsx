import { useState } from 'react';
import {useNavigate} from 'react-router-dom'


function Login()
{
    const [email, setEmail] = useState("")
    const [password, setPassword] = useState("")
    const [error, setError] = useState("")
    const navigate = useNavigate();

    return(
        <div>
            <label>Email</label>
            <input
                type="email"
                value = {email}
                onChange={(e) => {
                    setEmail(e.target.value)
                }}
                
            />
            <label>Password</label>
            <input
                type="password"
                value={password}
                onChange={(e) => {
                    setPassword(e.target.value)
                }}
            />
            <p>{error}</p>
            <button
                onClick={async () =>{
                    try
                    {
                        setError("") 
                        if(!email || !password)
                        {
                            setError("No email or password entered")
                            return
                        }
                        if(password.length <8) 
                        {
                            setError("Password must have at least 8 symbols")
                            return
                        }
                        const response = await fetch("http://localhost:8080/auth/login", {
                            credentials:"include",
                            method:"POST",
                            headers: {"Content-Type": "application/json"},
                            body: JSON.stringify({email, hashPassword:password})
                        })
                        if(response.ok)
                        {
                            navigate('/home');
                        }
                        else
                        {
                            setError("Wrong email or password")
                        }
                    }
                    catch(error)
                    {
                        setError("Could not reach the server")
                    }
                }}
            >
                Login
            </button>
            <button
                onClick={(e)=>{
                    navigate('/auth/register')
                }}
            >
                Register
            </button>
        </div>
    )
}
export default Login