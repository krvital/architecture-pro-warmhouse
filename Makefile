api-docs:
	docker compose -f ./schemas/api/docker-compose.yml up -d

api-docs-stop:
	docker compose -f ./schemas/api/docker-compose.yml down
