# Serviço de Redes — Infraestrutura Docker

Projeto de cadastro de aparelhos de rede (Switch, Roteador, Firewall, etc.)
usando Docker, MySQL, Nginx e uma API REST em Spring Boot.

## Tecnologias

- **API**: Java 21 + Spring Boot + Spring Data JPA
- **Banco de dados**: MySQL 8
- **Proxy reverso**: Nginx
- **Frontend**: HTML + JS puro
- **Orquestração**: Docker Compose

## Como executar

1. Tenha o Docker Desktop instalado e rodando.
2. Na raiz do projeto, rode:

   ```
   docker compose up --build
   ```

3. Acesse:
   - Frontend: http://localhost
   - API direta: http://localhost:8080/devices (se quiser testar sem o Nginx, exponha a porta no compose)
   - API via proxy: http://localhost/api/devices

4. Para parar e remover os containers:

   ```
   docker compose down
   ```

   Para apagar também o volume do banco (resetar os dados):

   ```
   docker compose down -v
   ```

## Estrutura

```
.
├── docker-compose.yml
├── .env                      # credenciais do banco (não versionar em produção)
├── serviceo-redes/           # API Spring Boot
│   ├── Dockerfile
│   └── src/...
├── frontend/
│   └── index.html
└── nginx/
    └── nginx.conf
```

## Rotas da API

| Método | Rota            | Descrição                  |
|--------|-----------------|-----------------------------|
| GET    | /devices        | Lista todos os dispositivos |
| GET    | /devices/{id}   | Busca um dispositivo por ID |
| POST   | /devices        | Cria um novo dispositivo    |
| PUT    | /devices/{id}   | Atualiza um dispositivo     |
| DELETE | /devices/{id}   | Remove um dispositivo       |

Via Nginx, todas essas rotas ficam acessíveis em `/api/devices` (ex: `POST /api/devices`).
