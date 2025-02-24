Para criar um JWT, acesse <https://token.dev> e preencha:

Algorithm: "none"

Payload:

```json
{
    "sub": "e2fcfbcf-4d3c-4d60-9fbb-75e4f12df7da",
    "iss": "https://oidc.domain.com/realm",
    "exp": 32503680000,
    "scope": "openid email profile",
    "name": "My Name",
    "email": "myname@email.com",
    "user_id": "12345-6",
    "roles": [
        "workflow",
        "workflow:role:create",
        "workflow:role:delete",
        "workflow:role:list",
        "workflow:role:update"
    ]
}
```

Copie a string e adicione um "." no final:

eyJ0eXAiOiJKV1QiLCJhbGciOiJub25lIn0.eyJzdWIiOiJlMmZjZmJjZi00ZDNjLTRkNjAtOWZiYi03NWU0ZjEyZGY3ZGEiLCJpc3MiOiJodHRwczovL29pZGMuZG9tYWluLmNvbS9yZWFsbSIsImV4cCI6MzI1MDM2ODAwMDAsInNjb3BlIjoib3BlbmlkIGVtYWlsIHByb2ZpbGUiLCJuYW1lIjoiTXkgTmFtZSIsImVtYWlsIjoibXluYW1lQGVtYWlsLmNvbSIsInVzZXJfaWQiOiIxMjM0NS02Iiwicm9sZXMiOlsid29ya2Zsb3ciLCJ3b3JrZmxvdzpyb2xlOmNyZWF0ZSIsIndvcmtmbG93OnJvbGU6ZGVsZXRlIiwid29ya2Zsb3c6cm9sZTpsaXN0Iiwid29ya2Zsb3c6cm9sZTp1cGRhdGUiXX0.