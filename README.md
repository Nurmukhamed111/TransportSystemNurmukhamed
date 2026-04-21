# Transport Management System 🚌

Полнофункциональная система управления транспортом от **Нұрмұхамед Жұманазар**

## 🎯 Описание

Transport Management System (TMS) - это современное веб-приложение для управления автобусными маршрутами, парком автобусов и пассажирами. Система включает:

- ✅ Регистрацию пользователей с верификацией по email
- 📧 Отправку кодов подтверждения на почту
- 🔐 Администраторскую панель управления
- 👥 Управление пользователями
- 📊 Аналитику и статистику
- 🎨 Современный черно-белый дизайн
- 📱 Адаптивный интерфейс
- 🚀 RESTful API

## 🛠 Технологии

- **Backend**: Java 17, Spring Boot 3.2.5
- **Web**: Spring Web MVC, REST API
- **Email**: Spring Mail (SMTP)
- **Frontend**: HTML5, CSS3, JavaScript
- **Build**: Maven
- **Server**: Embedded Tomcat

## 📋 Требования

- Java 17 или выше
- Maven 3.6+
- SMTP сервер для отправки писем (Gmail, Yandex, etc.)

## 🚀 Установка и запуск

### 1. Клонирование репозитория
```bash
git clone <repository-url>
cd TransportManagementSystemNurmukhamed
```

### 2. Конфигурация Email

Отредактируйте файл `src/main/resources/application.properties`:

```properties
# Для Gmail:
spring.mail.username=your-email@gmail.com
spring.mail.password=your-app-password

# Для Yandex:
spring.mail.host=smtp.yandex.ru
spring.mail.username=your-email@yandex.ru
spring.mail.password=your-password

# Для других провайдеров используйте их SMTP параметры
```

**Для Gmail с двухфакторной аутентификацией:**
1. Перейти в https://myaccount.google.com/security
2. Включить двухфакторную аутентификацию
3. Создать App Password
4. Использовать App Password в конфигурации

### 3. Сборка проекта

```bash
.\mvnw.cmd clean package -DskipTests
```

### 4. Запуск приложения

```bash
java -jar target/TransportManagementSystemNurmukhamed-0.0.1-SNAPSHOT.jar
```

Или используйте Maven:
```bash
.\mvnw.cmd spring-boot:run
```

### 5. Доступ к приложению

- **Веб-интерфейс**: http://localhost:9090
- **Регистрация**: http://localhost:9090/register.html
- **Админ-панель**: http://localhost:9090/admin

## 📖 API Документация

### Эндпоинты Аутентификации

#### 1. Регистрация
```http
POST /api/auth/register
Content-Type: application/json

{
  "firstName": "Нұрмұхамед",
  "lastName": "Жұманазар",
  "email": "user@example.com",
  "password": "password123",
  "phoneNumber": "+7 (700) 123-45-67"
}
```

**Ответ:**
```json
{
  "message": "Пользователь успешно зарегистрирован. Проверьте вашу почту для верификации.",
  "userId": 1,
  "email": "user@example.com"
}
```

#### 2. Подтверждение Email
```http
POST /api/auth/verify-email?userId=1&verificationCode=123456
```

**Ответ:**
```json
{
  "message": "Email успешно верифицирован!",
  "userId": 1
}
```

#### 3. Переотправка кода
```http
POST /api/auth/resend-verification-code?userId=1
```

#### 4. Получение информации пользователя
```http
GET /api/auth/user/1
```

#### 5. Проверка email
```http
GET /api/auth/check-email/test@example.com
```

### Эндпоинты Администратора

#### 1. Вход в админ-панель
```http
POST /api/admin/login?password=admin123
```

**Default пароль**: `admin123`

#### 2. Получить всех пользователей
```http
GET /api/admin/users/all
```

#### 3. Получить верифицированных пользователей
```http
GET /api/admin/users/verified
```

#### 4. Получить неверифицированных пользователей
```http
GET /api/admin/users/unverified
```

#### 5. Получить статистику
```http
GET /api/admin/dashboard-stats
```

#### 6. Обновить пользователя
```http
PUT /api/admin/users/{userId}
Content-Type: application/json

{
  "firstName": "Новое имя",
  "lastName": "Новая фамилия",
  "phoneNumber": "+7 (700) 999-99-99"
}
```

#### 7. Сделать администратором
```http
POST /api/admin/users/{userId}/make-admin
```

#### 8. Удалить права администратора
```http
POST /api/admin/users/{userId}/remove-admin
```

#### 9. Удалить пользователя
```http
DELETE /api/admin/users/{userId}
```

## 🧪 Тестирование в Postman

1. Импортируйте файл `Postman_Collection.json` в Postman
2. Обновите переменные окружения (email, пароль)
3. Запустите тесты

## 📁 Структура проекта

```
src/
├── main/
│   ├── java/com/example/TransportManagementSystemNurmukhamed/
│   │   ├── model/
│   │   │   ├── User.java              # Модель пользователя с верификацией
│   │   │   ├── Bus.java               # Модель автобуса
│   │   │   ├── Passenger.java         # Модель пассажира
│   │   │   └── TransportService.java  # Модель сервиса
│   │   ├── controller/
│   │   │   ├── AuthController.java    # API аутентификации
│   │   │   ├── AdminController.java   # Админ-панель API
│   │   │   ├── BusController.java     # API автобусов
│   │   │   ├── PageController.java    # Навигация страниц
│   │   │   └── ...
│   │   └── service/
│   │       ├── UserService.java       # Логика пользователей
│   │       └── EmailService.java      # Отправка писем
│   └── resources/
│       ├── application.properties     # Конфигурация
│       ├── static/
│       │   └── register.html          # Страница регистрации
│       └── templates/
│           └── admin.html             # Админ-панель
```

## 🎨 Дизайн

- **Цветовая схема**: Черно-белая
- **Шрифт**: Segoe UI, system-ui
- **Анимации**: Плавные переходы и появления
- **Иконки**: Unicode 🚌 👥 📊 ✅
- **Адаптивность**: Мобильный, планшет, ПК

## 🔐 Безопасность

- Коды подтверждения действуют 15 минут
- Хеширование пароль рекомендуется добавить в production
- CORS включен для localhost
- Валидация всех входных данных

## 📞 Контакты

- **Разработчик**: Нұрмұхамед Жұманазар
- **Email**: nurmukhamed@example.com
- **Версия**: 1.0.0

## 📝 Лицензия

© 2024 Transport Management System. Все права защищены.

## 🆘 Устранение неполадок

### Приложение не стартует

**Проблема**: Port 9090 уже занят
```bash
# Измените порт в application.properties
server.port=8080
```

### Письма не отправляются

**Проблема**: Неверные SMTP параметры
1. Проверьте учетные данные email
2. Убедитесь в подключении к интернету
3. Проверьте логи приложения

### Ошибка при компиляции

```bash
# Очистите кэш Maven и загрузите зависимости заново
.\mvnw.cmd clean dependency:resolve
```

## 🚀 Будущие улучшения

- [ ] Интеграция с БД (MySQL, PostgreSQL)
- [ ] OAuth2 аутентификация
- [ ] SMS верификация
- [ ] Мобильное приложение
- [ ] Карты и GPS отслеживание
- [ ] Платежи и билеты
- [ ] WebSocket для real-time обновлений

---

**Создано с ❤️ от Нұрмұхамед Жұманазар**

