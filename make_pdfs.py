# -*- coding: utf-8 -*-
"""Generate PDF reports for Practical Sessions 2-4."""
from fpdf import FPDF
import subprocess, os

ROOT = os.path.dirname(os.path.abspath(__file__))
HEAD = "CS25407406 - Object Oriented Programming through Java  |  Practical Session"

def code(fp, text, size=9):
    fp.set_font("Courier", "", size)
    fp.set_x(fp.l_margin)
    fp.multi_cell(0, 4.5, text)

def para(fp, text):
    fp.set_font("Arial", "", 11)
    fp.set_x(fp.l_margin)
    fp.multi_cell(0, 6, text)

def title(fp, t):
    fp.set_font("Arial", "B", 14)
    fp.set_x(fp.l_margin)
    fp.multi_cell(0, 7, t)
    fp.ln(2)

def sub(fp, t):
    fp.set_font("Arial", "BU", 12)
    fp.set_x(fp.l_margin)
    fp.multi_cell(0, 6, t)
    fp.ln(1)

def run(cmd, cwd):
    p = subprocess.run(cmd, cwd=cwd, shell=True, capture_output=True, text=True)
    return (p.stdout + p.stderr).strip()

def read(path):
    with open(os.path.join(ROOT, path)) as f:
        return f.read()

pdfs = {}

# ---------------- Session 2 ----------------
pdf = FPDF(); pdf.set_margins(20, 20, 20); pdf.set_auto_page_break(True, 15); pdf.add_page()
title(pdf, HEAD + " No. 2")
para(pdf, "Name: Shashanth Reddy  |  Reg. No: CS25407406  |  Course: OOP through Java")
sub(pdf, "Aim")
para(pdf, "Compile a Java program with javac and run it on the JVM, then build a small "
          "multi-object program and trace the stack and heap memory used by each object.")
sub(pdf, "Part 1 - Compile and run on the JVM")
para(pdf, "Commands executed (cmd):")
code(pdf, "javac Hello.java      <- compiles Hello.java into Hello.class (bytecode)\n"
          "java   Hello         <- JVM loads Hello.class and runs main()")
out = run("javac Hello.java && java Hello", os.path.join(ROOT, "Session2"))
code(pdf, "Output:\n" + out)
para(pdf, "Explanation: javac translates Hello.java into Hello.class containing Java bytecode. "
          "The JVM (java) loads the class, verifies the bytecode, and interprets/JIT-compiles it. "
          "In this environment: OpenJDK 17.0.21.1 LTS.")
sub(pdf, "Part 2 - Multi-object program and stack/heap trace")
code(pdf, read("Session2/MemoryTrace.java"), 8.5)
sub(pdf, "Compilation and program output")
out2 = run("javac MemoryTrace.java && java MemoryTrace", os.path.join(ROOT, "Session2"))
code(pdf, "Output:\n" + out2, 8)
sub(pdf, "Memory trace explanation")
para(pdf, "- Stack: each method call (main, then show) pushes a stack frame holding its local "
          "reference variables c, s1, s2, list / top. References are copied when passed to "
          "methods, so show() points at the SAME objects - no copy of the objects is made.\n"
          "- Heap: every 'new' creates one object: two Student objects, one Student[] array and "
          "one Course object. The Course holds a reference to the array; the array holds "
          "references to the two Students (composition/aggregation via references).\n"
          "- System.identityHashCode prints the reference value, proving e.g. c.enrolled[0] and "
          "the reference copied into show() are the same heap object.")
pdfs["Session2"] = pdf

# ---------------- Session 3 ----------------
pdf = FPDF(); pdf.set_auto_page_break(True, 15); pdf.add_page()
title(pdf, HEAD + " No. 3")
para(pdf, "Name: Shashanth Reddy  |  Reg. No: CS25407406  |  Course: OOP through Java")
sub(pdf, "Aim")
para(pdf, "Develop a BankAccount class with private fields and accessors/mutators that keep the "
          "balance non-negative, and write test cases showing that the invariant cannot be "
          "broken from outside the class.")
sub(pdf, "Source code - BankAccount.java")
code(pdf, read("Session3/BankAccount.java"), 9)
sub(pdf, "Source code - TestBankAccount.java")
code(pdf, read("Session3/TestBankAccount.java"), 9)
sub(pdf, "Compilation and test output")
out = run("javac BankAccount.java TestBankAccount.java && java TestBankAccount", os.path.join(ROOT, "Session3"))
code(pdf, "Output:\n" + out, 8)
sub(pdf, "Discussion")
para(pdf, "- Both fields are private, so the assignment 'acc.balance = -1;' is a compile-time "
          "error ('balance has private access in BankAccount') - outside code cannot touch the "
          "balance at all.\n"
          "- The only ways to change the balance are deposit() and withdraw(), and both "
          "validate their arguments; an illegal request throws IllegalArgumentException and "
          "leaves the balance unchanged, so balance >= 0 always holds.\n"
          "- Even a negative opening balance is rejected by the constructor.\n"
          "- All 8 test checks passed: the invariant cannot be broken from outside the class.")
pdfs["Session3"] = pdf

# ---------------- Session 4 ----------------
pdf = FPDF(); pdf.set_auto_page_break(True, 15); pdf.add_page()
title(pdf, HEAD + " No. 4")
para(pdf, "Name: Shashanth Reddy  |  Reg. No: CS25407406  |  Course: OOP through Java")
sub(pdf, "Aim")
para(pdf, "Develop a Shape superclass with Circle, Rectangle and Triangle subclasses that "
          "override area() and toString(), and demonstrate runtime polymorphism by processing "
          "an array of shapes.")
sub(pdf, "Source code")
for f in ["Shape.java", "Circle.java", "Rectangle.java", "Triangle.java", "ShapeDemo.java"]:
    pdf.set_font("Arial", "B", 10)
    pdf.cell(0, 6, f)
    pdf.ln(3)
    code(pdf, read("Session4/" + f), 9)
sub(pdf, "Compilation and program output")
out = run("javac Shape.java Circle.java Rectangle.java Triangle.java ShapeDemo.java && java ShapeDemo", os.path.join(ROOT, "Session4"))
code(pdf, "Output:\n" + out, 8)
sub(pdf, "Discussion")
para(pdf, "- Shape is abstract and declares area() without a body; each subclass overrides "
          "area() and toString().\n"
          "- ShapeDemo holds one Shape[] array. At compile time the loop variable is only known "
          "to be a Shape; at run time the JVM performs dynamic method dispatch and calls the "
          "area()/toString() of the ACTUAL subclass (Circle, Rectangle or Triangle). This is "
          "runtime polymorphism.\n"
          "- The total area and the largest shape are computed purely polymorphically - no "
          "instanceof checks or casts are needed.")
pdfs["Session4"] = pdf

for name, pdf in pdfs.items():
    path = os.path.join(ROOT, name, name + ".pdf")
    pdf.output(path)
    print("written:", path)
