# 🔍 Lost & Found Management System
## Full Stack: Spring Boot + SQLite + HTML/JS Frontend

---

## 📁 Project Structure

```
lostandfound/
├── backend/                        ← Spring Boot REST API
│   ├── pom.xml
│   └── src/main/java/com/lostandfound/
│       ├── LostAndFoundApplication.java
│       ├── config/CorsConfig.java
│       ├── controller/
│       │   ├── UserController.java
│       │   ├── ItemController.java
│       │   ├── MatchRequestController.java
│       │   ├── NotificationController.java
│       │   └── StatsController.java
│       ├── model/
│       │   ├── User.java
│       │   ├── Item.java
│       │   ├── MatchRequest.java
│       │   └── Notification.java
│       ├── repository/
│       │   ├── UserRepository.java
│       │   ├── ItemRepository.java
│       │   ├── MatchRequestRepository.java
│       │   └── NotificationRepository.java
│       └── service/
│           ├── UserService.java
│           ├── ItemService.java
│           ├── MatchRequestService.java
│           └── NotificationService.java
├── frontend/
│   └── index.html                  ← Single-file React/JS frontend
├── LostAndFound_Postman_Collection.json
└── README.md
```

---

## ⚙️ Prerequisites

| Tool | Version | Download |
|------|---------|----------|
| Java JDK | 17+ | https://adoptium.net |
| Maven | 3.8+ | https://maven.apache.org |
| Browser | Any modern | - |
| Postman | Any | https://postman.com |

---

## 🚀 How to Run

### Step 1: Start the Backend

```bash
cd lostandfound/backend
mvn spring-boot:run
```

**OR** build and run the JAR:
```bash
mvn clean package -DskipTests
java -jar target/lostandfound-backend-1.0.0.jar
```

✅ Backend starts at: **http://localhost:8080**

SQLite database file `lostandfound.db` is auto-created in the current directory.

**Default Admin Credentials:**
- User ID: `ADM001`
- Password: `admin123`

---

### Step 2: Open the Frontend

Simply open `frontend/index.html` in any browser (double-click or drag to browser).

> No web server needed — it's a pure HTML/JS file!

---

### Step 3: Test with Postman

1. Open Postman
2. Click **Import**
3. Select `LostAndFound_Postman_Collection.json`
4. Collection appears with all endpoints grouped by category
5. Set base variable: `base_url = http://localhost:8080/api`

---

## 📡 API Endpoints Reference

### Users
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/users/register` | Register new user |
| POST | `/api/users/login` | Login (user or admin) |
| GET | `/api/users` | Get all users |
| GET | `/api/users/{userId}` | Get user by ID |
| PUT | `/api/users/{userId}/profile` | Update profile |

### Items
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/items` | Report lost/found item |
| GET | `/api/items` | Get all items |
| GET | `/api/items/{itemId}` | Get item by ID |
| GET | `/api/items/role/{LOST\|FOUND}` | Filter by role |
| GET | `/api/items/status/{status}` | Filter by status |
| GET | `/api/items/user/{userId}` | Items by user |
| GET | `/api/items/search?keyword=xxx` | Search items |
| GET | `/api/items/search?location=xxx` | Search by location |
| GET | `/api/items/search?type=Electronic` | Search by type |
| GET | `/api/items/expired?days=30` | Get expired items |
| PUT | `/api/items/{itemId}/status` | Update item status |
| DELETE | `/api/items/{itemId}` | Delete item |

### Match Requests
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/requests` | Create match request |
| GET | `/api/requests` | Get all requests |
| GET | `/api/requests/pending` | Get pending requests |
| PUT | `/api/requests/{requestId}/approve` | Admin: Approve |
| PUT | `/api/requests/{requestId}/reject` | Admin: Reject |

### Notifications
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/notifications/{userId}` | All notifications |
| GET | `/api/notifications/{userId}/unread` | Unread only |
| PUT | `/api/notifications/{userId}/mark-read` | Mark all read |
| POST | `/api/notifications` | Send notification |

### Stats
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/stats` | Dashboard statistics |

---

## 🗄️ Database (SQLite)

Tables auto-created by Hibernate JPA:
- `users`
- `items`
- `match_requests`
- `notifications`

Database file: `lostandfound.db` (in backend run directory)

---

## 📊 Item Status Flow

```
LOST_REPORTED ──┐
                ├──► MATCH_PENDING ──► MATCH_APPROVED ──► EXCHANGED
FOUND_REPORTED ─┘
```

## Item Types
- `Electronic` (brand, model, color)
- `Clothing` (size, color, material)
- `Document` (documentType, issuer, documentNumber)
- `Other` (color, distinguishingFeatures)

---

## 🔑 Sample Login Credentials

After registration, use your assigned User ID to login.

| Type | ID | Password |
|------|----|----------|
| Admin | ADM001 | admin123 |
| User | USR001 | (set during registration) |

---

## ⚡ Quick Test Flow (Postman)

1. **Register** → POST `/api/users/register`
2. **Login** → POST `/api/users/login` (note your userId)
3. **Report Lost Item** → POST `/api/items` with `"role":"LOST"`
4. **Report Found Item** → POST `/api/items` with `"role":"FOUND"`
5. **Create Match Request** → POST `/api/requests`
6. **Admin Login** → POST `/api/users/login` (ADM001/admin123)
7. **Approve Match** → PUT `/api/requests/REQ001/approve`
8. **Mark Exchanged** → PUT `/api/items/ITM001/status`
9. **View Stats** → GET `/api/stats`
