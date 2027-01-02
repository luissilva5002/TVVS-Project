## LDTS_1308 - ELIO



In this thrilling RPG game you become Elio, the last survivor on Earth. You will have to face several waves of different types of zombies to recover a powerful artifact that will end the Zombie Apocalypse that took over your planet. Every ten rounds a boss appears. At the end of each round, unlock new enhancements to become more powerful.



This project was developed by *Rodrigo Teixeira* (*up202404802@fe.up.pt*), *Rui Gomes* (*up202404805@fe.up.pt*) and *João Fernandes* (*up202406511@fe.up.pt*).

### UML DIAGRAM - FIRST VERSION

![UML Diagram](/resources/firstVersion.png)


### UML DIAGRAM - FINAL VERSION

![UML Diagram](/resources/finalVersion1.png)


### PREVIEW MOCKUPS

![Main Menu](/resources/mockups/menu/IntroMenu.png)
![Hero Selection](/resources/mockups/menu/CharacterSelectionMenu.png)
![Pause Menu](/resources/mockups/menu/PauseMenu.png)
![Planned In-Game Screen](/resources/mockups/game/GamePreview.png)

### IN-GAME SCREENSHOTS
![Main Menu Screenshot](/resources/screenshots/mainmenu.png)
![Hero Selection Screenshot](/resources/screenshots/characterselection.png)
![In-Game Screenshot 1](/resources/screenshots/gameplay1.png)
![In-Game Screenshot 2](/resources/screenshots/gameplay2.png)
![In-Game Screenshot 3](/resources/screenshots/gameplay3.png)
![Pause Menu Screenshot](/resources/screenshots/pausemenu.png)
![Level Up Screenshot](/resources/screenshots/levelup.png)
![Death Screen Screenshot](/resources/screenshots/death.png)
![Win Screen Screenshot](/resources/screenshots/win.png)


## Testing

Unit test suite developed with JUnit 5 for the TVVS course.

| Stage | Test class | Decision coverage |
|---|---|---|
| (a) Black-box (ECP and BVA) | `BlackBoxTests` | 3.14% (18 of 573 branches) |
| (b) + Property-based | `PBTests` | 4.71% (27 of 573 branches) |
| (c) + Structural (white-box) | `*WhiteBoxTests` | 97.21% (557 of 573 branches) |
| (d) + Mutation | `*MutationTests` | 97.38% (558 of 573 branches) |

### Coverage (a): black-box tests

![JaCoCo report after the black-box tests](docs/screenshots/coverage-a-black-box.png)

### Coverage (b): with property-based tests

![JaCoCo report after the property-based tests](docs/screenshots/coverage-b-property-based.png)

### Coverage (c): with white-box tests

![JaCoCo report after the white-box tests](docs/screenshots/coverage-c-white-box.png)

### Coverage (d): with mutation tests

![JaCoCo report after the mutation tests](docs/screenshots/coverage-d-mutation.png)

## Mutation testing

Mutation score measured with PIT 1.20.3.

| Stage | Mutants killed | Mutation score | Test strength |
|---|---|---|---|
| (e) Before mutation tests | 891 of 954 | 93.40% | 94% |
| (f) After mutation tests | 942 of 954 | 98.74% | 99% |

### Mutation score (e): before the mutation tests

![PIT report before the mutation tests](docs/screenshots/mutation-e-before.png)

### Mutation score (f): after the mutation tests

![PIT report after the mutation tests](docs/screenshots/mutation-f-after.png)
