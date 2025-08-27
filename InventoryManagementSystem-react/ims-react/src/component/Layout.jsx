import React from "react";
import Slidebar from "./Slidebar";

const Layout = ({children}) =>{
    return(
        <div className="layout">
            <Slidebar/>
            <div className="main-content">
                {children}
            </div>
        </div>
    );
}

export default Layout;