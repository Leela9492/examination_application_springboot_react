import axios from "axios";


const api=axios.create({
    baseURL:"http://localhost:8080"
});

//attaching token for every request to send to the backend application
api.interceptors.request.use(
    (config)=>{
        const token =localStorage.getItem("token");
        const publicEndpoints = ["/auth/login", "/auth/register"];

        const isPublic = publicEndpoints.some(endpoint =>
        config.url.includes(endpoint)
        );
        if(token && !isPublic){
            config.headers.Authorization=`Bearer ${token}`;
        }
        return config;
    },(error)=>Promise.reject(error)
);

export default api;