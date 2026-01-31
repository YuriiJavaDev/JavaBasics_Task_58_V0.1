# Asteroid Field Visualization (JavaBasics_Task_58_V0.1)

## 📖 Description
This program simulates a space shuttle's radar view of an asteroid field. It uses **nested for-loops** to generate a precise 5x7 grid of star symbols (⭐). The project demonstrates basic 2-dimensional rendering in a console environment.

## 📋 Requirements Compliance
Task 58:
**Render a 5x7 rectangle of star symbols.**

**Requirements:**
- Implement an outer loop for 5 rows.
- Implement an inner loop for 7 columns.
- Use `System.out.print("⭐ ")` for inline symbols.
- Use `System.out.println()` to break lines after each row.

## 🚀 Architectural Stack
- **Iteration Patterns**: Nested loops for matrix-like output.
- **Console UI**: Character-based graphics rendering.

## 🏗️ Implementation Details
- **The Outer Loop**: Executes 5 times, controlling the "height" of the field.
- **The Inner Loop**: Executes 7 times for every outer iteration, creating the "width".
- **Total Stars**: $5 \times 7 = 35$ asteroids rendered on screen.

## 📋 Expected result
```text
⭐ ⭐ ⭐ ⭐ ⭐ ⭐ ⭐ 
⭐ ⭐ ⭐ ⭐ ⭐ ⭐ ⭐ 
⭐ ⭐ ⭐ ⭐ ⭐ ⭐ ⭐ 
⭐ ⭐ ⭐ ⭐ ⭐ ⭐ ⭐ 
⭐ ⭐ ⭐ ⭐ ⭐ ⭐ ⭐
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── AsteroidField.java # Main Entry Point & Logic

Code
```java
package com.yurii.pavlenko;

public class AsteroidField {
    public static void main(String[] args) {

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 7; j++) {
                System.out.print("⭐ ");
            }
            
            System.out.println();
        }
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
