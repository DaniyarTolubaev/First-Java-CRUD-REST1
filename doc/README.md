# Documentation screenshots checklist

Capture genuine screenshots from your own running application and API client. Do not use mockups or generated screenshots. Save the images in this `doc/` directory, for example as `01-application-running.png`.

- [ ] Application running locally, showing the successful Spring Boot startup and port.
- [ ] `GET /api/customers` showing the customer list.
- [ ] `GET /api/customers/{id}` showing one customer.
- [ ] `POST /api/customers` showing the request body and `201 Created` response.
- [ ] `PUT /api/customers/{id}` showing the updated customer and `200 OK`.
- [ ] `DELETE /api/customers/{id}` showing `204 No Content`.
- [ ] Filter request `GET /api/customers?name=John`, showing matching results.
- [ ] A request for a nonexistent customer showing `404 Not Found` and the JSON error.
- [ ] `GET /api/customers/statistics` showing its dynamic count and the partner ID placeholder (until replaced with the partner's real ID).

Swagger UI at `http://localhost:8080/swagger-ui.html` or Postman can be used to capture the API examples. Ensure the request URL and response status are visible where practical.
