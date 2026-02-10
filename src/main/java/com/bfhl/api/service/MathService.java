package com.bfhl.api.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class MathService {

    /**
     * Generate Fibonacci series up to n terms
     * 
     * @param n number of terms
     * @return List of Fibonacci numbers
     */
    public List<Integer> generateFibonacci(int n) {
        List<Integer> fibonacci = new ArrayList<>();

        if (n <= 0) {
            return fibonacci;
        }

        if (n >= 1) {
            fibonacci.add(0);
        }
        if (n >= 2) {
            fibonacci.add(1);
        }

        for (int i = 2; i < n; i++) {
            int next = fibonacci.get(i - 1) + fibonacci.get(i - 2);
            fibonacci.add(next);
        }

        return fibonacci;
    }

    /**
     * Filter prime numbers from an array
     * 
     * @param numbers input array
     * @return List of prime numbers
     */
    public List<Integer> filterPrimes(int[] numbers) {
        List<Integer> primes = new ArrayList<>();

        for (int num : numbers) {
            if (isPrime(num)) {
                primes.add(num);
            }
        }

        return primes;
    }

    /**
     * Check if a number is prime
     * 
     * @param n number to check
     * @return true if prime, false otherwise
     */
    private boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        if (n == 2) {
            return true;
        }
        if (n % 2 == 0) {
            return false;
        }

        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }

    /**
     * Calculate LCM (Least Common Multiple) of an array
     * 
     * @param numbers input array
     * @return LCM value
     */
    public int calculateLCM(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            throw new IllegalArgumentException("Array cannot be empty");
        }

        int lcm = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            lcm = lcm(lcm, numbers[i]);
        }

        return lcm;
    }

    /**
     * Calculate LCM of two numbers
     * 
     * @param a first number
     * @param b second number
     * @return LCM of a and b
     */
    private int lcm(int a, int b) {
        return Math.abs(a * b) / gcd(a, b);
    }

    /**
     * Calculate HCF/GCD (Highest Common Factor/Greatest Common Divisor) of an array
     * 
     * @param numbers input array
     * @return HCF value
     */
    public int calculateHCF(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            throw new IllegalArgumentException("Array cannot be empty");
        }

        int hcf = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            hcf = gcd(hcf, numbers[i]);
        }

        return hcf;
    }

    /**
     * Calculate GCD of two numbers using Euclidean algorithm
     * 
     * @param a first number
     * @param b second number
     * @return GCD of a and b
     */
    private int gcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);

        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }
}
