# Kotlin Perfect Number

[![CI](https://github.com/halilozel1903/KotlinPerfectNumber/actions/workflows/ci.yml/badge.svg)](https://github.com/halilozel1903/KotlinPerfectNumber/actions/workflows/ci.yml)

A small Kotlin program that finds perfect numbers.

A **perfect number** is equal to the sum of its proper divisors, which are all its divisors except itself. 6 is perfect, because 1 + 2 + 3 = 6.

```kotlin
fun properDivisors(number: Int): List<Int> = (1..number / 2).filter { number % it == 0 }

fun isPerfectNumber(number: Int): Boolean =
    number > 1 && properDivisors(number).sum() == number
```

A proper divisor is at most half of the number, so the search can stop there.

```text
6 = 1 + 2 + 3
28 = 1 + 2 + 4 + 7 + 14
496 = 1 + 2 + 4 + 8 + 16 + 31 + 62 + 124 + 248
8128 = 1 + 2 + 4 + 8 + 16 + 32 + 64 + 127 + 254 + 508 + 1016 + 2032 + 4064
```

These are the only perfect numbers up to 10,000. The next one is 33,550,336. The code is in [`Main.kt`](src/main/kotlin/Main.kt).

## Run

You need JDK 17 or newer. The Gradle wrapper downloads the rest.

```sh
./gradlew run
./gradlew test
```

## Support

If this project helps you, you can [buy me a coffee](https://www.buymeacoffee.com/halilozel1903).

## License

MIT, see [LICENSE](LICENSE).
