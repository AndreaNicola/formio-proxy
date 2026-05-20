# formio-proxy

Minimal Spring Boot proxy for handling file uploads and downloads, intended for integration with Form.io.

The application exposes a multipart upload endpoint, stores the file in memory, and returns a response containing the uploaded file name, size, and download URL.

## Requirements

- Java 21
- Maven, or the Maven Wrapper included in the project

## Stack

- Spring Boot 3.5.3
- Spring Web
- Springdoc OpenAPI UI
- Lombok

## Local Run

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

On Linux/macOS:

```bash
./mvnw spring-boot:run
```

By default, the application starts at:

```text
http://localhost:8080
```

## Configuration

The main property is `formio.proxy.host`, used to build the URL returned after upload.

In `src/main/resources/application.properties`:

```properties
formio.proxy.host=${FORMIO_PROXY_HOST:http://localhost:8080}
spring.servlet.multipart.max-file-size=10MB
```

To set a different host through an environment variable:

```powershell
$env:FORMIO_PROXY_HOST="https://example.com"
.\mvnw.cmd spring-boot:run
```

## API

### Upload file

```http
POST /upload
Content-Type: multipart/form-data
```

Form parameter:

| Name | Type | Description |
| --- | --- | --- |
| `file` | file | File to upload |

Example with `curl`:

```bash
curl -F "file=@documento.pdf" http://localhost:8080/upload
```

Response:

```json
{
  "url": "http://localhost:8080/download/documento.pdf",
  "name": "documento.pdf",
  "size": 12345
}
```

### Download file

```http
GET /download/{filename}
```

Example:

```bash
curl -O http://localhost:8080/download/documento.pdf
```

## OpenAPI Documentation

With the application running, the Swagger UI is available at:

```text
http://localhost:8080/swagger-ui/index.html
```

## Test

On Windows:

```powershell
.\mvnw.cmd test
```

On Linux/macOS:

```bash
./mvnw test
```

## Storage Notes

The current implementation (`MyMapStorageImpl`) uses an in-memory `HashMap`.

This means that:

- uploaded files are lost when the application restarts;
- storage is not shared across multiple application instances;
- it is not intended for production use unless `MyStorage` is replaced with real persistence.

For production environments, consider implementing `MyStorage` using a filesystem, database, S3, or another object storage service.
