setup: generate_rsa
	npm ci
	npx build-frontend
	./gradlew clean installBootDist

start:
	./build/install/app-boot/bin/app

boot:
	./gradlew bootRun

test: generate_rsa
	./gradlew test

lint:
	./gradlew checkstyleMain

generate_rsa:
	mkdir -p certs
	openssl genpkey -algorithm RSA -out certs/private.pem -pkeyopt rsa_keygen_bits:2048
	openssl pkey -in certs/private.pem -pubout -out certs/public.pem

.PHONY: setup start boot test lint generate_rsa

