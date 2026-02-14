
import numpy as np
import matplotlib.pyplot as plt

class MathToolkit:

    def __init__(self, func):
        self.func = func

    def derivative(self, x, h=1e-5):
        return (self.func(x + h) - self.func(x - h)) / (2 * h)

    def newton_method(self, x0, tol=1e-6, max_iter=100):
        x = x0
        for _ in range(max_iter):
            f = self.func(x)
            df = self.derivative(x)
            if abs(df) < 1e-10:
                break
            x_new = x - f / df
            if abs(x_new - x) < tol:
                return x_new
            x = x_new
        return x

    def bisection_method(self, a, b, tol=1e-6, max_iter=100):
        if self.func(a) * self.func(b) > 0:
            raise ValueError("Function must have opposite signs at endpoints.")

        for _ in range(max_iter):
            c = (a + b) / 2
            if abs(self.func(c)) < tol:
                return c
            if self.func(a) * self.func(c) < 0:
                b = c
            else:
                a = c
        return (a + b) / 2

    def integrate_trapezoidal(self, a, b, n=1000):
        x = np.linspace(a, b, n)
        y = self.func(x)
        area = np.sum((y[:-1] + y[1:]) * (x[1:] - x[:-1]) / 2)
        return area

    def plot_function(self, xmin=-10, xmax=10, root=None):
        x = np.linspace(xmin, xmax, 400)
        y = self.func(x)

        plt.axhline(0)
        plt.plot(x, y, label="f(x)")

        if root is not None:
            plt.scatter(root, 0, label="Root")

        plt.legend()
        plt.show()


def main():
    
    func = lambda x: x**3 - 4*x - 9

    toolkit = MathToolkit(func)

    newton_root = toolkit.newton_method(3)
    bisection_root = toolkit.bisection_method(2, 3)
    derivative_at_2 = toolkit.derivative(2)
    integral = toolkit.integrate_trapezoidal(0, 5)

    print("Newton root:", newton_root)
    print("Bisection root:", bisection_root)
    print("Derivative at x=2:", derivative_at_2)
    print("Integral from 0 to 5:", integral)

    toolkit.plot_function(-5, 5, root=newton_root)


if __name__ == "__main__":
    main()

