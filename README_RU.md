# Standard Fabric 1.21.11

Чистая стандартная Fabric-заготовка под Minecraft 1.21.11.

## Что внутри

- Minecraft: `1.21.11`
- Fabric Loader: `0.18.1`
- Fabric Loom Remap: `1.14.10`
- Fabric API: `0.141.4+1.21.11`
- Java: `21`
- Основной entrypoint: `ru.raidmine.standardfabric.StandardFabricMod`
- Клиентский entrypoint: `ru.raidmine.standardfabric.client.StandardFabricClient`

## Как открыть

1. Установи JDK 21.
2. Открой папку проекта в IntelliJ IDEA как Gradle-проект.
3. Дождись загрузки зависимостей.
4. Для сборки выполни:

```bash
gradle build
```

После сборки готовый `.jar` будет в:

```text
build/libs/standard-fabric-1.21.11-1.0.0.jar
```

## Важно

В архиве нет `gradlew`, потому что Gradle Wrapper требует бинарный `gradle-wrapper.jar`.
Самый простой вариант: установить Gradle локально и выполнить `gradle build`.
Потом можно создать wrapper командой:

```bash
gradle wrapper --gradle-version 9.2.1
```

## Где менять данные мода

- ID мода: `src/main/resources/fabric.mod.json`
- Название/описание: `src/main/resources/fabric.mod.json`
- Версия мода: `gradle.properties`
- Java-код: `src/main/java/ru/raidmine/standardfabric/`
