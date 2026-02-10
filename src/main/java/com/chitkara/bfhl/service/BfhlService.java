package com.chitkara.bfhl.service;

import com.chitkara.bfhl.model.ApiRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BfhlService {

    @Autowired
    private GeminiAIService geminiAIService;

    public Object processRequest(ApiRequest request) {
        if (request.getFibonacci() != null) {
            return generateFibonacci(request.getFibonacci());
        } else if (request.getPrime() != null) {
            return filterPrimes(request.getPrime());
        } else if (request.getLcm() != null) {
            return calculateLCM(request.getLcm());
        } else if (request.getHcf() != null) {
            return calculateHCF(request.getHcf());
        } else if (request.getAI() != null) {
            return geminiAIService.getAIResponse(request.getAI());
        }
        throw new IllegalArgumentException("No valid key found in request");
    }

    private List<Integer> generateFibonacci(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Fibonacci input must be non-negative");
        }
        if (n > 100) {
            throw new IllegalArgumentException("Fibonacci input too large (max 100)");
        }

        List<Integer> fibonacci = new ArrayList<>();
        if (n == 0) {
            return fibonacci;
        }
        
        fibonacci.add(0);
        if (n == 1) {
            return fibonacci;
        }
        
        fibonacci.add(1);
        for (int i = 2; i < n; i++) {
            fibonacci.add(fibonacci.get(i - 1) + fibonacci.get(i - 2));
        }
        return fibonacci;
    }

    private List<Integer> filterPrimes(List<Integer> numbers) {
        if (numbers == null || numbers.isEmpty()) {
            throw new IllegalArgumentException("Prime array cannot be empty");
        }
        if (numbers.size() > 1000) {
            throw new IllegalArgumentException("Prime array too large (max 1000 elements)");
        }

        List<Integer> primes = new ArrayList<>();
        for (Integer num : numbers) {
            if (num == null) {
                continue;
            }
            if (num < 0) {
                throw new IllegalArgumentException("Prime numbers must be non-negative");
            }
            if (isPrime(num)) {
                primes.add(num);
            }
        }
        return primes;
    }

    private boolean isPrime(int n) {
        if (n < 2) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;
        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }

    private long calculateLCM(List<Integer> numbers) {
        if (numbers == null || numbers.isEmpty()) {
            throw new IllegalArgumentException("LCM array cannot be empty");
        }
        if (numbers.size() > 100) {
            throw new IllegalArgumentException("LCM array too large (max 100 elements)");
        }

        long lcm = numbers.get(0);
        if (lcm == 0) {
            throw new IllegalArgumentException("LCM cannot be calculated with zero");
        }
        if (lcm < 0) {
            throw new IllegalArgumentException("LCM numbers must be positive");
        }

        for (int i = 1; i < numbers.size(); i++) {
            if (numbers.get(i) == null) {
                throw new IllegalArgumentException("LCM array contains null values");
            }
            if (numbers.get(i) <= 0) {
                throw new IllegalArgumentException("LCM numbers must be positive");
            }
            lcm = lcm(lcm, numbers.get(i));
            if (lcm > Long.MAX_VALUE / 2) {
                throw new IllegalArgumentException("LCM result too large");
            }
        }
        return lcm;
    }

    private long lcm(long a, long b) {
        return Math.abs(a * b) / gcd(a, b);
    }

    private long calculateHCF(List<Integer> numbers) {
        if (numbers == null || numbers.isEmpty()) {
            throw new IllegalArgumentException("HCF array cannot be empty");
        }
        if (numbers.size() > 100) {
            throw new IllegalArgumentException("HCF array too large (max 100 elements)");
        }

        long hcf = numbers.get(0);
        if (hcf <= 0) {
            throw new IllegalArgumentException("HCF numbers must be positive");
        }

        for (int i = 1; i < numbers.size(); i++) {
            if (numbers.get(i) == null) {
                throw new IllegalArgumentException("HCF array contains null values");
            }
            if (numbers.get(i) <= 0) {
                throw new IllegalArgumentException("HCF numbers must be positive");
            }
            hcf = gcd(hcf, numbers.get(i));
        }
        return hcf;
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}
