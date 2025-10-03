api-docs:
	docker compose -f ./schemas/api/docker-compose.yml up -d

api-docs-stop:
	docker compose -f ./schemas/api/docker-compose.yml down

run-services:
	docker compose -f ./apps/docker-compose.yml up -d

stop-services:
	docker compose -f ./apps/docker-compose.yml down
