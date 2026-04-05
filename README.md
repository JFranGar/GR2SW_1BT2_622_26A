# GR2SW_1BT2_622_26A
# 📱 MobileStore — GR2SW_1BT2_622_26A

Aplicación Web desarrollada con **Java**, **JSP**, **Servlets**, **Hibernate ORM** y **PostgreSQL**, como parte de la Tarea 2 de Aplicaciones Web con IA.

---

## 🛠 Tecnologías Utilizadas

| Tecnología | Versión |
|---|---|
| Java | 21 |
| Apache Tomcat | 10.1.54 |
| Hibernate ORM | 6.4.4.Final |
| PostgreSQL | 16 (Docker) |
| Maven | 3.x |
| Docker | 24.x o superior |
| GitHub Copilot | Asistente IA |

---

## ✅ Requisitos Previos

Antes de ejecutar el proyecto, asegúrate de tener instalado:

- Java JDK 21
- Apache Tomcat 10.1.54
- Docker Desktop
- IntelliJ IDEA

---

## 🚀 Pasos para Ejecutar el Proyecto

### 1. Clonar el repositorio

```bash
git clone https://github.com/TU_USUARIO/GR2SW_1BT2_622_26A.git
cd GR2SW_1BT2_622_26A

```

# 2. Levantar la base de datos con Docker

```bash# Construir y levantar el contenedor de PostgreSQL
# Construir y levantar el contenedor de PostgreSQL
 docker-compose up -d
# Detener y eliminar TODO incluyendo los datos
 docker-compose down -v