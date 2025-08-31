import java.math.BigInteger;
import java.util.*;

// sieve of atkin :thinking:
// authors: aaron jackson, trigg dudley, joshua okonkwo
public class IBMMarch {
    public static void main(String[] args) {

        System.out.println("Starting!\n");

        /*
         * EXPECTED RESULTS FOR GIVEN SKIPS:
         * (note i cannot guarantee with 100% accuracy these are correct past 0 skips
         * but i am like 90% sure since i got these results more than once
         * though it is also possible the algoirithm may not actually work properly and
         * cuts off early lol
         * but no i dont think so via testing it goes all the way so this should be
         * right!!!!!!)
         * actually looking back on it it might not work since with 4+ skips it seems to
         * be in an infintie loop
         * but it might be because its going through so many possibilites honestly idk
         * good luck debugging
         * 
         * 0: 73939133
         *     no known false positives as of now
         * 1: 3733799959397 (373379995 is non prime)
         *     719333633399 is a known false positive
         * 2: 238339393693993337 (238, 2383393936 is non prime)
         *     37397599997419331 is a known false positive
         * 3: 373975999974193317739 (373975, 373975999974, 373975999974193317 is non prime)
         *     no known false positives as of now
         * 4:
         */

        // String output = "0"; // do not touch
        // String altOutput = "0"; // also do not touch
        String newOutput = "0"; // also also do not touch

        // skips determines how many skips there will be
        int skips = 2; //CHANGE THIS VALUE TO 5 FOR THE PROBLEM

        // output = (iterate("", output, skips));
        // altOutput = (altIterate("", altOutput, skips));
        newOutput = (newIterate("", newOutput, skips));

        System.out.println();

        // System.out.println("longest sequence: " + output);
        // System.out.println("longest sequence: " + altOutput);
        System.out.println("longest sequence: " + newOutput);

        System.out.print("skips (if any): "); // if more skips are returned then there should be just run it again
        // System.out.print(scanForNonPrimes(output));
        // System.out.println(scanForNonPrimesFast(altOutput));
        System.out.println(scanForNonPrimesFast(newOutput));

        // brute force prime check
        // can definitely do the probable prime multiple times to check, but idk
        // System.out.println("Confirm prime?: " + isPrime(new BigInteger(output)));
        // System.out.println("Confirm prime?: " + isPrime(new BigInteger(altOutput)));

        // longestSequenceGuarantee = new BigInteger(iterateGuarantee("", "0"));

        System.out.println("Done!");
    }

    // helps to simplify code :D
    static String isLargest(String compare, String largest) {
        String output;

        BigInteger compareBI = new BigInteger(compare);
        // System.out.println(" compareBI: " + compareBI);
        BigInteger largestBI = new BigInteger(largest);
        // System.out.println(" largestBI: " + largestBI);

        if (compareBI.compareTo(largestBI) > 0) { // if new num is larger
            output = compare;
            System.out.println("    new largest: \033[32m" + compare + "\033[0m");
            return output;
        } else { // if old num is larger
            // System.out.println("    largest: \033[32m" + largest + "\033[0m");
            return largest; // i want to die
        }
    }

    static String newIterate(String in, String out, int skips) {

        // System.out.println("\033[34mNEW SET 0 - 9 STARTING:\033[0m");

        for (int i = 0; i < 10; i++) {

            String newIn = in + String.valueOf(i);

            //removes all the cringe 0's at the start
            //make it run like 15% faster
            if (newIn.substring(0, 1).equals("0")) {
                continue;
            }

            System.out.println("trying: \033[33m" + newIn + "\033[0m");

            // if it is not a prime
            if (!(listOptions(in).contains(newIn))) {

                // System.out.println(" NOT PRIME!");

                // checks if skips are allowed or not
                // System.out.println("    \033[34mSkips remaining: " + skips + "\033[0m");
                // System.out.println("    \033[34mAttempting to skip...\033[0m");
                if (skips <= 0) {
                    if (i != 9) {
                        // System.out.println("        \033[34mSkip failed, will still proceed with set\033[0m");
                        continue;
                    }
                    // System.out.println("        \033[32mSkip failed! No more skips available!\033[0m");
                    // has finished iterating through 0 - 9
                    // System.out.println("\033[34m" + in + "X IS DEAD\033[0m");
                    return out; // this is essential
                }

                // System.out.println("        \033[32mSkip succeeded! SKIPPING!----------------\033[0m");
                int newSkips = skips - 1;

                out = isLargest(newIn, out);
                out = newIterate(newIn, out, newSkips);
            } else {
                // System.out.println("    \033[31mPRIME!\033[0m");
    
                out = isLargest(newIn, out);
                out = newIterate(newIn, out, skips);
            }

        }
        return out;
    }

    static String altIterate(String in, String out, int skips) {
        /*
         * noting what josh said, this method is what he said
         * if you dont know what josh said then god help you
         * 
         * also i am like 50% sure this will return the same result as the other method
         * and therefore this method is less efficient and actually more prone to lying
         * as a result
         * but i mean who knows ive only tested up to like 2 skips
         * so anything is possible :)
         * 
         * note that this method can still lie lol just like the other one
         * this is just the algorithm that will cover all numbers
         * 
         * also this can definitely be shortened a lot but i am too lazy to do that now
         * if it works it works honestly
         */

        for (int i = 0; i < 10; i++) {
            String newIn = in + String.valueOf(i);
            System.out.println("newIn: " + newIn);

            System.out.println("    primes available: " + listOptions(in));

            // BigInteger newInBI = new BigInteger(newIn);

            // if it is a non prime:
            if (!(listOptions(in).contains(newIn))) {

                // failsafe - this is why it dont work btw
                System.out.println("    skips: " + skips);
                if (skips <= 0) {
                    System.out.println("        dead");
                    return out;
                }

                System.out.println("--------SKIPPING!");
                int newSkips = skips - 1;

                BigInteger newInBI = new BigInteger(newIn);
                System.out.println("    newInBI: " + newInBI);
                BigInteger largest = new BigInteger(out);
                System.out.println("    largest: " + largest);

                if (newInBI.compareTo(largest) > 0) {
                    out = newIn;
                    System.out.println("; newOut: " + out);
                } else {
                    System.out.println("; newOut(same): " + out);
                }

                out = altIterate(newIn, out, newSkips);

            }

            // if it is a prime:
            BigInteger newInBI = new BigInteger(newIn);
            System.out.println("newInBI: " + newInBI);
            BigInteger largest = new BigInteger(out);
            System.out.println("largest: " + largest);

            System.out.print(newInBI.compareTo(largest));
            if (newInBI.compareTo(largest) > 0) {
                out = newIn;
                System.out.println("; newOut: " + out);
            } else {
                System.out.println("; newOut(same): " + out);
            }

            out = altIterate(newIn, out, skips);

        }

        return out;
    }

    static String iterate(String in, String out, int skips) {
        /*
         * IMPORTANT: THIS METHOD CAN LIE!!!!
         * BECAUSE BY NATURE IT USES isProbablePrime METHOD, RANDOM CHANCE CAN SOMETIME
         * PROVIDE A FALSE ANSWER
         * IT IS PROBABLY GOOD PRACTICE TO DOUBLE CHECK THE INTENDED ANSWER IS PRODUCED
         * FROM THIS
         * THE SOLUTION TO FIX THIS IS BY FIXING IT IN THE listOptions METHOD
         * 
         * Will return an array of strings
         * the first value will be the largest string
         * subsequent values will be the ones skipped
         */

        // handling skips -- old and needs to be fixed
        if (listOptions(in).size() == 0) {

            // failsafe
            if (skips <= 0) {
                return out;
            }

            System.out.println("--------SKIPPING!");
            int newSkips = skips - 1;

            for (int i = 0; i < 10; i++) {
                String newIn = in + String.valueOf(i);

                BigInteger newInBI = new BigInteger(newIn);
                System.out.println("newInBI: " + newInBI);
                BigInteger largest = new BigInteger(out);
                System.out.println("largest: " + largest);

                // update skipped nums in out -- i dint think this is relveant anymore but who
                // knwos

                if (newInBI.compareTo(largest) > 0) {
                    // out[out.length - skips] = newIn; //just do this manually at the end lol
                    out = newIn;
                    System.out.println("; newOut: " + out);
                } else {
                    System.out.println("; newOut(same): " + out);
                }

                out = iterate(newIn, out, newSkips);
            }

            return out; // this maybe be used?? if something breaks try uncommenting this

        }

        // for calculating subsequent prime numbers
        for (int i = 0; i < listOptions(in).size(); i++) {
            String newIn = "";

            try {
                newIn = listOptions(in).get(i);
            } catch (Exception E) { // just in case it breaks
                // System.out.println("lol try again");
                out = iterate(in, out, skips);
                return out;
            }

            BigInteger newInBI = new BigInteger(newIn);
            System.out.println("newInBI: " + newInBI);
            BigInteger largest = new BigInteger(out);
            System.out.println("largest: " + largest);

            System.out.print(newInBI.compareTo(largest));
            if (newInBI.compareTo(largest) > 0) {
                out = newIn;
                System.out.println("; newOut: " + out);
            } else {
                System.out.println("; newOut(same): " + out);
            }

            out = iterate(newIn, out, skips);
        }

        return out;
    }

    static List<String> listOptions(String in) {
        // will return an list of the possible prime numbers that can be created from
        // adding a digit 0-9
        // if none is possible, returns an empty list

        List<String> output = new ArrayList<String>();
        String test = in;

        for (int i = 0; i < 10; i++) {
            test = in + String.valueOf(i);

            BigInteger check = new BigInteger(test); // HOLY flip ADDING PROBABILITY MAKES IT RANDOM LMAO
            if (check.isProbablePrime(1)) {
                output.add(test);
            }
        }

        return output;
    }

    static List<String> scanForNonPrimesFast(String in) {
        // will return nonprimes in an arraylist
        List<String> out = new ArrayList<String>();
        String test = in;

        for (int i = 1; i < test.length() - 1; i++) {
            BigInteger testBI = new BigInteger(test.substring(0, i));
            if (!testBI.isProbablePrime(1)) {
                out.add(testBI.toString());
            }
        }

        return out;
    }

    static boolean isPrime(BigInteger num) {
        // Assumes that num is a non-negative natural number

        // We know 0 is not a prime number
        if (num.equals(new BigInteger("0"))) {
            return false;
        }

        // We know 1 is not a prime number
        if (num.equals(new BigInteger("1"))) {
            return false;
        }

        BigInteger i = new BigInteger("2");
        // This will loop from 2 to int(sqrt(x))
        while ((i.multiply(i)).compareTo(num) <= 0) {

            // Check if num is divisible by i without leaving a remainder
            if (num.mod(i).equals(new BigInteger("0"))) {

                // This means that n has a factor in between 2 and sqrt(n)
                // So it is not a prime number
                return false;
            }
            i = i.add(new BigInteger("1")); // i++
        }
        // If we did not find any factor in the above loop,
        // then n is a prime number
        return true;
    }
}