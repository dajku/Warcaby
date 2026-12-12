# Warcaby – Technologie programowania, lista 4

System do rozgrywek w warcaby klasyczne (8x8) w architekturze klient–serwer.
Iteracja 1: konsolowy klient, weryfikacja ruchów na serwerze, zasady 1–4
(ustawienie początkowe, naprzemienne tury, ruch piona do przodu, pojedyncze bicie).

## Autorzy

| Imię i nazwisko | GitHub | Zakres pracy |
|---|---|---|
| _do uzupełnienia_ | dajku | _do uzupełnienia_ |
| _do uzupełnienia_ | _do uzupełnienia_ | _do uzupełnienia_ |

## Wymagania

- Java 25
- Maven 3.9+

## Budowanie i testy

```bash
mvn clean package
mvn test
```

## Uruchomienie

W osobnych terminalach:

```bash
mvn compile exec:java@server
mvn compile exec:java@client
mvn compile exec:java@client
```

Ruch wpisuje się w kliencie w formacie `A3-B4` (pole startowe – pole docelowe).

## Struktura projektu

```
src/main/java/pl/warcaby/
  model/     plansza, pola, piony, ruch
  logic/     zasady gry i przebieg rozgrywki
  protocol/  format wiadomości klient–serwer, parsowanie ruchów
  server/    serwer i obsługa połączeń graczy
  client/    klient konsolowy
docs/uml/    diagramy UML
```
