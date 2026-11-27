import turtle
import time

sc = turtle.Screen()

print("Hello! Yes, it runs in Python, not in Java.")
def check(b, c, d):
    if b == 0:
        b = 120

    if c == 0:
        c = "grey"

    if d == 0:
        d = 1


time.sleep(2)
a = 0

a = int(input("How many sides do you want? (0 for a circle, negative number to stop the program): "))
if a >= 0:
    b = int(input("How long do you want the perimeter to be? "))
    c = input("What colour do you want the lines to be? ")
    d = int(input("How thick do you want the lines to be? "))
    check(b, c, d)

    x = turtle.Turtle()
    x.pensize(d)
    x.pencolor(c)

    if a > 0:
        for i in range(a):
            x.forward(b / a)
            x.right(360 / a)

    elif a == 0:
        x.circle(b / (2 * 3.14))


turtle.done()
