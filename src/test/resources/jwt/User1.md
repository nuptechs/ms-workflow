Para criar um JWT, acesse <https://token.dev> e preencha:

Algorithm: "none"

Payload:

```json
{
    "sub": "e2fcfbcf-4d3c-4d60-9fbb-75e4f12df7da",
    "iss": "https://oidc.domain.com/realm",
    "exp": 32503680000,
    "scope": "openid email profile",
    "name": "Meu Nome",
    "email": "meunome@email.com",
    "user_id": "12345-6",
    "roles": [
        "atend",
        "atend:executor:manter",
        "atend:os:glosar",
        "atend:os:gerar",
        "atend:os:executar",
        "atend:os:encaminhar",
        "atend:os:cancelar",
        "atend:os:atestar"
    ]
}
```

Copie a string e adicione um "." no final:

eyJ0eXAiOiJKV1QiLCJhbGciOiJub25lIn0.eyJzdWIiOiJlMmZjZmJjZi00ZDNjLTRkNjAtOWZiYi03NWU0ZjEyZGY3ZGEiLCJpc3MiOiJodHRwczovL29pZGMuZG9tYWluLmNvbS9yZWFsbSIsImV4cCI6MzI1MDM2ODAwMDAsInNjb3BlIjoib3BlbmlkIGVtYWlsIHByb2ZpbGUiLCJuYW1lIjoiTWV1IE5vbWUiLCJlbWFpbCI6Im1ldW5vbWVAZW1haWwuY29tIiwidXNlcl9pZCI6IjEyMzQ1LTYiLCJyb2xlcyI6WyJhdGVuZCIsImF0ZW5kOmV4ZWN1dG9yOm1hbnRlciIsImF0ZW5kOm9zOmdsb3NhciIsImF0ZW5kOm9zOmdlcmFyIiwiYXRlbmQ6b3M6ZXhlY3V0YXIiLCJhdGVuZDpvczplbmNhbWluaGFyIiwiYXRlbmQ6b3M6Y2FuY2VsYXIiLCJhdGVuZDpvczphdGVzdGFyIl19.