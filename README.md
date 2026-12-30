# Simplified DES in Java

An exercise to understand how the [Data Encryption Standard](https://en.wikipedia.org/wiki/Data_Encryption_Standard) works: bit permutations, 16 rounds of a Feistel network, then Triple DES. It is written from scratch, with a small Swing interface.

> Student project, made by a team of three in the third year of a computer science degree at INU Champollion (2022). The subject was proposed by F. Pouit.

> [!WARNING]
> Do not use it to protect real data. DES itself is obsolete, and this version is a simplified one.

![Window to encrypt and decrypt a message](docs/preview.png)

## Differences with the real DES

As asked by the subject, the S-boxes and the key permutations are drawn at random instead of using the standard tables. As a result:

- the output is not compatible with any other DES implementation
- a message can only be decrypted by the object that encrypted it, even with the same master key

## Getting started

Requires Java 11 or later.

```sh
git clone https://github.com/LucasVbr/data-encryption-standard.git
cd data-encryption-standard
javac -encoding UTF-8 -d out $(find src -name '*.java')
java -cp out ui.App
```

In code:

```java
TripleDes cipher = new TripleDes();
int[] encrypted = cipher.crypte("Hello World!");
String message = cipher.decrypte(encrypted);
```

The tests use JUnit 5, included in `lib`. Run them from an IDE such as IntelliJ IDEA, with `test` marked as the test folder.

## Changes since the project was handed in

Version [1.0.0](https://github.com/LucasVbr/data-encryption-standard/tree/v1.0.0) is the original. Later fixes, made with the help of Claude:

- Triple DES lost data about one time out of three, on a message of 43 characters
- encrypting a second message made the first one impossible to decrypt
- some characters, such as `€`, could not be encrypted
- the interface shows the encrypted message in hexadecimal, and no longer needs IntelliJ IDEA to run

## Authors

- [Gaël Burguès](https://github.com/Gagl08)
- [Laurian Dufrechou](https://github.com/Laurian-Dufrechou)
- [Lucàs Vabre](https://github.com/LucasVbr)

Their [report](docs/compte-rendu.pdf) (in French) explains the steps of the project.
