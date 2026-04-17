# Garment Simulator

This project uses the **Abstract Factory** design pattern to model a garment simulator with matching outfit families.

## Why Abstract Factory Fits

The assignment requires creating **related products** such as tops, pants, and shoes in multiple **style variants** like Professional, Casual, and Party. Abstract Factory is a good fit because it creates families of related objects while keeping the client code independent from concrete classes.

With this design:

- each factory creates a matching outfit family
- the driver works with interfaces instead of specific garment classes
- new styles can be added without changing the core client logic

This solves the main problem of ensuring that garments belong to the same style family and do not conflict with one another.

## Example

- `ProfessionalGarmentFactory` creates a professional top, pants, and shoes
- `CasualGarmentFactory` creates a casual top, pants, and shoes
- `PartyGarmentFactory` creates a party top, pants, and shoes

The driver tests each factory and confirms that all garments in the outfit match.
