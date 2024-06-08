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
        "atend:change:approve",
        "atend:change:cancel",
        "atend:change:enforce",
        "atend:change:inspect",
        "atend:change:request",
        "atend:change:schedule",
        "atend:deploy:restart",
        "atend:settings:update"
    ]
}
```

Copie a string e adicione um "." no final:

eyJ0eXAiOiJKV1QiLCJhbGciOiJub25lIn0.eyJzdWIiOiJlMmZjZmJjZi00ZDNjLTRkNjAtOWZiYi03NWU0ZjEyZGY3ZGEiLCJpc3MiOiJodHRwczovL29pZGMuZG9tYWluLmNvbS9yZWFsbSIsImV4cCI6MzI1MDM2ODAwMDAsInNjb3BlIjoib3BlbmlkIGVtYWlsIHByb2ZpbGUiLCJuYW1lIjoiTWV1IE5vbWUiLCJlbWFpbCI6Im1ldW5vbWVAZW1haWwuY29tIiwidXNlcl9pZCI6IjEyMzQ1LTYiLCJyb2xlcyI6WyJrdWJlcGl0Iiwia3ViZXBpdDpjaGFuZ2U6YXBwcm92ZSIsImt1YmVwaXQ6Y2hhbmdlOmNhbmNlbCIsImt1YmVwaXQ6Y2hhbmdlOmVuZm9yY2UiLCJrdWJlcGl0OmNoYW5nZTppbnNwZWN0Iiwia3ViZXBpdDpjaGFuZ2U6cmVxdWVzdCIsImt1YmVwaXQ6Y2hhbmdlOnNjaGVkdWxlIiwia3ViZXBpdDpkZXBsb3k6cmVzdGFydCIsImt1YmVwaXQ6c2V0dGluZ3M6dXBkYXRlIl19.