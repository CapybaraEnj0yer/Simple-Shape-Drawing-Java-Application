#Java Swing Paint Application

A modular drawing application built in Java using the Swing framework. It provides a customizable canvas for drawing geometric shapes with real-time preview rendering.

#Features:
Draw lines, rectangles, ovals, and triangles.
Native color selection and adjustable line thickness.
Support for both outlined and filled shapes.
Directional drawing so shapes render correctly regardless of mouse drag direction.

#Technical Architecture:
Polymorphism: All shapes inherit from an abstract DrawnShape base class. The core rendering loop leverages polymorphism to draw shapes without type checking.
Factory Pattern: Shape instantiation is decoupled from the UI, handled dynamically via a factory method based on the selected tool.
Scalability: Follows the Open-Closed Principle, allowing new shapes to be added without modifying the core canvas logic.

#How to Run:
Run the main code file SimplePaint.java to start the programm
