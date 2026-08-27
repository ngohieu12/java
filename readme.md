# Backend

## Tập lệnh maven
| Lệnh         | Ý nghĩa                                | Maven                    |
| ------------ | -------------------------------------- | ------------------------ |
| `mvn`        | Maven cài trên máy                     | Dùng version hệ thống    |
| `mvnw`       | Maven Wrapper                          | Dùng version của project |
| `./mvnw`     | Chạy `mvnw` trong thư mục hiện tại     | Wrapper                  |
| `mvnw.cmd`   | Wrapper cho Windows CMD                | Wrapper                  |
| `.\mvnw.cmd` | Wrapper cho Windows PowerShell         | Wrapper                  |


## Build and run
./mvnw clean package

## Run
java -jar target\demo-0.0.1-SNAPSHOT.jar

## Run with Spring Boot
./mvnw spring-boot:run
./mvnw clean spring-boot:run

# Frontend

## Compile 1 lần
npm run build
## Tự động compile khi sửa .scss
npm run dev