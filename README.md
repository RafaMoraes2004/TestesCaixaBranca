# **NOTAÇÃO DE FLUXO DE GRAFO**

## **1º Método**
![alt text](image.png)

## **2º Método**
![alt text](image-1.png)

---

# **COMPLEXIDADE CICLOMÁTICA**

---

## *Método: conectarBD()*

### **Contagem de Nós (N = 6):**
- Início  
- `Connection conn = null`  
- `try { Class.forName + DriverManager.getConnection }`  
- `catch (Exception e) { }`  
- `return conn`  
- Fim  

### **Contagem de Arestas (E = 6):**
- Início → conn = null  
- conn = null → try  
- try → return conn (sucesso)  
- try → catch (exceção)  
- catch → return conn  
- return conn → Fim  

### **Cálculo:**
M = E - N + 2P
M = 6 - 6 + 2(1)
M = 0 + 2
M = 2*


---

## *Método: verificarUsuario(String login, String senha)*

### **Contagem de Nós (N = 9):**
- Início  
- `sql = ""` + `conn = conectarBD()`  
- Montar SQL  
- `try { st.executeQuery(sql) }`  
- `if (rs.next())`  
- `result = true` + `nome = rs.getString()`  
- `catch (Exception e)`  
- `return result`  
- Fim  

### **Contagem de Arestas (E = 10):**
- Início → sql = ""  
- sql = "" → Montar SQL  
- Montar SQL → try  
- try → if(rs.next()) [sucesso]  
- if → result = true [true]  
- if → return result [false]  
- result=true → return result  
- try → catch (exceção)  
- catch → return result  
- return result → Fim  

### **Cálculo:**
M = E - N + 2P
M = 10 - 9 + 2(1)
M = 1 + 2
M = 3*



---

## *PROGRAMA COMPLETO*

### **Contagem de Nós (N = 13):**
- Início  
- verificarUsuario() iniciado  
- `sql=""` + chamada `conectarBD()`  
- Subgrafo conectarBD → conn=null  
- Subgrafo conectarBD → try Driver  
- Subgrafo conectarBD → catch  
- Subgrafo conectarBD → return conn  
- Montar SQL  
- try executeQuery  
- if(rs.next())  
- result=true  
- catch verificarUsuario  
- return result  
- Fim  

### **Contagem de Arestas (E = 16):**
- Início → verificarUsuario  
- verificarUsuario → sql=""  
- sql="" → conectarBD  
- conectarBD → conn=null  
- conn=null → try  
- try → return conn (sucesso)  
- try → catch (exceção)  
- catch → return conn  
- return conn → Montar SQL  
- Montar SQL → try  
- try → if(rs.next())  
- if → result=true (true)  
- if → return result (false)  
- result=true → return result  
- try → catch  
- catch → return result  
- return result → Fim  

### **Cálculo:**
M = E - N + 2P
M = 17 - 14 + 2(1)
M = 3 + 2
M = 5*


# **CAMINHOS BÁSICOS**

**C1:** Início → verificarUsuario → conectarBD (sucesso) → Montar SQL → executeQuery (sucesso) → rs.next(true) → result=true → return → Fim  

**C2:** Início → verificarUsuario → conectarBD (sucesso) → Montar SQL → executeQuery (sucesso) → rs.next(false) → return → Fim  

**C3:** Início → verificarUsuario → conectarBD (sucesso) → Montar SQL → executeQuery (exceção) → catch → return → Fim  

**C4:** Início → verificarUsuario → conectarBD (exceção) → catch → return(null) → Montar SQL → executeQuery (erro conn=null) → Fim  

**C5:** Início → verificarUsuario → conectarBD (exceção) → catch → Montar SQL → executeQuery (falha) → catch → return → Fim  