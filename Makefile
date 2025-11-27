.PHONY: build test run docker-build docker-up docker-down k6-test playwright-test

build:
	./mvnw clean package -DskipTests

test:
	./mvnw test

run:
	docker-compose up -d db
	./mvnw spring-boot:run

docker-build:
	docker-compose build

docker-up:
	docker-compose up -d

docker-down:
	docker-compose down

playwright-test:
	npx playwright test

k6-test:
	k6 run k6/performance-test.js
