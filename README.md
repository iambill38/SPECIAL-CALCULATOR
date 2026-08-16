# Calculator Pro

A modern calculator built with Java Swing that goes beyond the basics. Dark theme with lime accents, a real-time calculation history panel, and an interface that feels good to use.

![License](https://img.shields.io/badge/license-MIT-blue)
![Java](https://img.shields.io/badge/java-26-orange)
![Status](https://img.shields.io/badge/status-active-success)

---

## Features

### Core Functionality
- All the basic math: addition, subtraction, multiplication, division
- Works with decimals for precise calculations
- Catches mistakes before they happen (prevents bad input and division by zero)
- Quick clear button or backspace to fix typos

### What Makes It Different
- **Dark theme with lime green accents**: Easy on the eyes and looks professional
- **Built-in history panel**: Never lose track of what you calculated—your last 10 operations stay visible on the right
- **Color-coded buttons**: Operators glow in lime, numbers in a calming blue so your brain knows what's what
- **Big, readable display**: Styled like calculators that actually work, not default components
- **Feels responsive**: The interface reacts to what you're doing with smooth hover effects

---

## Design Tokens

| Element | Color | Usage |
|---------|-------|-------|
| Dark Background | `#111317` | Main frame |
| Lime Accent | `#00FF88` | Operators, highlights |
| Storm Blue | `#1E3250` | Button panels, display |
| Text Color | `#D7DDE5` | Secondary text |

---

## Technologies

- **Language**: Java 26
- **UI Framework**: Swing
- **Build Tool**: Maven
- **IDE**: NetBeans 25+
- **Package**: com.mycompany.calculatorgui

---

## Requirements

- **Java Development Kit (JDK)**: Version 26 or higher
- **Maven**: 3.8.0+
- **NetBeans**: 25+ (optional, for IDE support)

---

## Installation & Setup

### Get the Code
```bash
git clone https://github.com/yourusername/calculator-gui.git
cd calculator-gui
```

### Build It
```bash
mvn clean compile
```

### Run It

Choose whichever works best for you:

**With Maven:**
```bash
mvn exec:java -Dexec.mainClass="com.mycompany.calculatorgui.CalculatorGUI"
```

**From NetBeans:**
Just open the project, right-click, and hit "Run Project" (or press F6)

**From the command line:**
```bash
cd target/classes
java com.mycompany.calculatorgui.CalculatorGUI
```

---

## How to Use

The calculator works like you'd expect, with a few nice additions:

1. Click number buttons to enter values
2. Tap an operator (+, −, ×, ÷) to set what calculation you want to perform
3. Enter your second number
4. Hit the equals button to get your result
5. Your calculation automatically appears in the history panel on the right

**Quick shortcuts:**
- Click "C" to start fresh and clear everything
- Click the back arrow (←) to delete just the last digit
- The history panel keeps your last 10 calculations so you can review your work

### Example
```
Enter 15
Click +
Enter 3
Click =
You see: 18 (saved to history)
```

---

## Project Structure

```
CalculatorGUI/
├── src/main/java/com/mycompany/calculatorgui/
│   ├── CalculatorGUI.java          (Entry point / Main class)
│   └── Calculatorface.java         (UI logic & calculations)
├── pom.xml                          (Maven configuration)
└── README.md                        (This file)
```

### File Descriptions

| File | Purpose |
|------|---------|
| `CalculatorGUI.java` | Entry point with `main()` method; launches the application |
| `Calculatorface.java` | Core calculator class; handles UI design, button logic, and math operations |
| `pom.xml` | Maven dependencies and build configuration |

---

## Key Methods

### `Calculatorface.java`
- **`handleKeyPress(ActionEvent)`** – Processes button clicks and updates display
- **`evaluate()`** – Performs arithmetic based on operator and operands
- **`addToHistory(String)`** – Stores calculation in history panel (max 10 entries)
- **`clearDisplay()`** – Resets calculator state
- **`deleteLastChar()`** – Removes last entered digit
- **`createButton(String)`** – Builds styled buttons with color coding

---

## Features Implemented

- Basic arithmetic operations (+, −, ×, ÷)
- Decimal point support
- Input validation
- Division by zero handling
- Calculation history tracking
- Clear and delete functions
- Dark theme with custom color palette
- Professional UI with Swing components
- Maven build automation

---

## Future Enhancements

- Keyboard input support (number keys, Enter, Escape)
- Scientific mode (square root, power, trigonometry)
- Memory functions (M+, M−, MR, MC)
- Calculation export to clipboard
- Theme switcher (light/dark mode)
- Persistent history saved to file
- Unit converter integration

---

## Known Issues

- History panel shows last 10 calculations only (by design)
- No keyboard support yet (planned for v2.0)
- Display precision limited to Java double precision

---

## License

This project is licensed under the **MIT License** – see the LICENSE file for details.

---

## Author

**Christian Kongolo**
- Portfolio: [Your Portfolio URL]
- GitHub: [@yourusername](https://github.com/yourusername)
- Email: your.email@example.com

---

## Contributing

Found a bug? Have an idea to make it better? Contributions are welcome.

1. Fork the repository
2. Create a branch for your changes (`git checkout -b feature/YourFeatureName`)
3. Commit your work (`git commit -m 'Add YourFeatureName'`)
4. Push to your fork (`git push origin feature/YourFeatureName`)
5. Open a pull request with details about what you changed and why

---

## Support

Running into trouble or have an idea? Here's what to do:

1. Take a look at existing [Issues](https://github.com/yourusername/calculator-gui/issues) to see if someone's already reported it
2. If it's something new, open a new issue and describe what happened
3. Help us debug by mentioning your Java version and operating system

---

## References & Resources

- [Java Swing Documentation](https://docs.oracle.com/javase/tutorial/uiswing/)
- [Maven Getting Started](https://maven.apache.org/guides/getting-started/)
- [NetBeans IDE Guide](https://netbeans.apache.org/kb/index.html)

---

---

**Last Updated**: August 2026  
**Version**: 1.0.0  
**Status**: Stable

---
