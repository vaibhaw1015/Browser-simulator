# Browser History Simulator

A lightweight Java console application that simulates how a web browser manages page navigation (visiting pages, going backward, and moving forward) using the Stack data structure.

This project is built to demonstrate the practical application of the **Last In, First Out (LIFO)** property of stacks in software design.

## Features

- **Visit Page**: Visit a new URL. The simulator pushes the previous page onto the `Back` stack and clears the `Forward` stack.
- **Back**: Navigate to the previously visited page. The current page is pushed onto the `Forward` stack.
- **Forward**: Return to a page you went back from.
- **Show Current Page**: Quickly check the current URL you are viewing.
- **Show History**: View the current state of both the `Back` and `Forward` history stacks.

## How it Works Internally

The simulator uses three primary variables:
1. **Back Stack**: Stores previously visited pages. The top of this stack is the page you return to when you go Back.
2. **Forward Stack**: Stores pages you went back from. The top of this stack is the page you navigate to when you go Forward.
3. **Current Page**: Stores the URL of the page currently being viewed.

## How to Run

1. Clone this repository.
2. Compile the Java files:
   ```bash
   javac -d bin src/*.java
   ```
3. Run the application:
   ```bash
   java -cp bin Main
   ```
