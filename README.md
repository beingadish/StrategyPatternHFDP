# War of Clans: Strategy Pattern Study

Learning project that implements the Strategy design pattern from **Head First Design Patterns (Eric Freeman, Elisabeth Robson)**. It keeps character roles separate from weapon behaviors so weapons can be swapped at runtime without changing character code.

## What this project demonstrates

- Strategy pattern: encapsulate interchangeable behaviors behind a common interface.
- Composition over inheritance: characters hold a `WeaponBehaviour` instead of hardcoding attacks.
- Safe defaults: `NoWeapon` is a null-object strategy that avoids extra checks.
- Runtime flexibility: callers can change a character's weapon while the program runs.

## Why this pattern exists

- Problem: Different characters need different attack behaviors, and those behaviors should change without rewriting character classes.
- Solution: Extract weapon logic into strategy objects that all follow `WeaponBehaviour`. Characters delegate `fight()` to the strategy, enabling new weapons without modifying existing characters.

## Code structure

- Package `characters`: context classes that own a `WeaponBehaviour` field and delegate attacks via `fight()`.
- Package `weapons`: strategy interface plus concrete behaviors (`SwordBehaviour`, `BowAndArrowBehaviour`, `AxeBehaviour`, `KnifeBehaviour`, `NoWeapon`).
- Entry point `WarOfClans`: wires characters and weapons to show default and swapped behaviors.

## How objects interact at runtime

1. Each character instance is created with a default `WeaponBehaviour` (or `NoWeapon` for a neutral start).
2. Calling `fight()` triggers `weaponBehaviour.useWeapon()`, so the actual attack depends on the injected strategy.
3. `setWeapon()` can replace the strategy at any time. After replacement, `fight()` immediately uses the new behavior.

## Reading guide (step-by-step)

1. Start with `weapons/WeaponBehaviour` to see the contract every weapon obeys.
2. Skim each concrete weapon class to notice how behavior changes while the interface stays the same.
3. Read `characters/Character` to see how contexts store and delegate to a weapon strategy.
4. Look at concrete characters to confirm they differ only by their default weapon choice.
5. Run through `WarOfClans` to observe the call sequence and a live weapon swap on the `Knight`.

## How this relates to real-world systems

- Payment processors choosing different pricing engines per region.
- Recommendation systems swapping ranking strategies for A/B tests.
- Feature toggles that replace one algorithm with another without redeploying callers.
- Game engines letting players switch equipment while keeping avatar code stable.

## Running the demo

- Compile: `mvn compile`
- Run: `mvn exec:java -Dexec.mainClass=WarOfClans` (requires the Maven Exec plugin in your environment) or run the `WarOfClans` main class from your IDE.

## Notes for interview prep

- Pattern intent: define a family of algorithms, encapsulate each one, make them interchangeable.
- Benefits: open for extension (add weapons), closed for modification (no character changes). Reduces conditional logic.
- Trade-offs: more objects, need to manage strategy lifecycle and defaults.
