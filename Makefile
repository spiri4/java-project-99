setup:
	npm ci
	npx build-frontend
	./gradlew clean installDist

start:
	./build/install/app/bin/app

boot:
	./gradlew bootRun

test:
	./gradlew test

lint:
	./gradlew checkstyleMain

.PHONY: setup start boot test lint

