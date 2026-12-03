 <!--navbar code start-->
    <nav class="navbar navbar-expand-lg navbar-dark bg-dark">
        <div class="conatainer-fluid">
            <a href="./index.jsp" class="navbar-brand fw-bold"><%= application.getAttribute("appName") %></a>
            <button type="button" class="navbar-toggler" data-bs-toggle="collapse" data-bs-target="#mynav">
                <span class="navbar-toggler-icon">

                </span>
            </button>
            <div class="collapse navbar-collapse" id="mynav">
                <ul class="navbar-nav ms-auto">
                <%
                String role=(String)session.getAttribute("userRole");
                if(role==null){
                %>
                    <li class="nav-item">
                        <a href="./login.jsp" class="nav-link">Login</a>
                    </li>
                    <li class="nav-item">
                        <a href="./register.jsp" class="nav-link">Register</a>
                    </li>
                    <%
                }else if(role.equals("user")){
                	
                
                    %>
                    <!--hiring person Links-->
                      <li class="nav-item">
                        <a href="./userDashboard.jsp" class="nav-link">Dashboard</a>
                    </li>
                      <li class="nav-item">
                        <a href="./logOutServlet" class="nav-link">Logout</a>
                    </li>
                    
                     <!--hiring person Links ends-->
                     <%
                }else if(role.equals("employer")){
                     %>
                     <!--emplyer Links-->
                     <li class="nav-item">
                        <a href="./employeDashboard.jsp" class="nav-link">Dashboard</a>
                    </li>
                      <li class="nav-item">
                        <a href="./logOutServlet" class="nav-link">Logout</a>
                    </li>
                    
                      <!--emplyer Links ends-->
                      <%
                     }else if(role.equals("admin")){
                     
                      %>
                      <!--admin Links-->
                        <li class="nav-item">
                        <a href="./adminPanel.jsp" class="nav-link">Admin Panel</a>
                    </li>
                      <li class="nav-item">
                        <a href="./logOutServlet" class="nav-link">Logout</a>
                    </li>

                      <!--admin Links ends-->
                      <%
                     }
                      %>
               
                </ul>

            </div>

        </div>
        
    </nav>

    <!--navbar code end-->