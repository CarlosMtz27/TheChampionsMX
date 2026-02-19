# TheChampionMx

Proyecto Java con arquitectura en capas para la gestión de partidos, equipos, jugadores y estadísticas de la ChampionsMx.  

---

## Estructura del Proyecto
```
TheChampionMx/
│── .idea/ # Configuración de IntelliJ IDEA
│── .mvn/ # Configuración de Maven
│── src/
│ ├── main/
│ │ ├── java/
│ │ │ └── mx/uacm/edu/championsmx/
│ │ │ ├── controlador/ # Controladores de la aplicación
│ │ │ ├── dao/ # Acceso a datos (Data Access Object)
│ │ │ ├── modelo/ # Entidades del dominio (JPA / Hibernate)
│ │ │ ├── servicio/ # Lógica de negocio y servicios
| | | ├── util/ # Clase de utilidad para gestionar la conexion a la base de datos usando JPA 
│ │ │ └── vista/ # Vistas (Swing)
│ │ │ ├── componentes/ # Componentes reutilizables
│ │ │ ├── modales/ # Ventanas modales (detalles, equipos, goles)
│ │ │ ├── Main.java # Punto de entrada
│ │ └── resources/
│ │ └── META-INF/
│ │ └── persistence.xml # Configuración de JPA / Hibernate
│── test/ # pruebas unitarias

```

---

## Tecnologías Utilizadas

- **Java 24**
- **Maven**
- **Swing** (interfaz gráfica)
- **JPA / Hibernate** (persistencia)
- **MariaDB** (base de datos)

---

## Configuración

1. Clonar el repositorio:
   ```bash
   git clone https://github.com/usuario/TheChampiosMx.git
   ```
   
2. Imporratar el proyecto como proyecto Maven
3. Configurar la base de datos en persistence.xml
  <property name="javax.persistence.jdbc.url" value="jdbc:mariadb://localhost:3306/championsmx"/>
  <property name="javax.persistence.jdbc.user" value="root"/>
  <property name="javax.persistence.jdbc.password" value="tu_contraseña"/>
  <property name="javax.persistence.jdbc.driver" value="org.mariadb.jdbc.Driver"/>
4. Ejecutar la clase Main para inicar la aplicación
