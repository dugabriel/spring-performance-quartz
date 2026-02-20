APP_IMAGE=quartz-performance:latest

build:
	docker build -t $(APP_IMAGE) .

up:
	docker compose up -d --build

down:
	docker compose down

logs:
	docker compose logs -f --tail=200
