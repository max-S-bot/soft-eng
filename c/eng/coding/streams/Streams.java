import java.util.Arrays;
import java.util.List;
import java.util.stream.*;

//https://claude.ai/share/30a422a5-495f-4872-873b-7b130125ec86

public class Streams {

  /*
   * Returns true if its argument is a single-character string and a vowel.
   */
  public boolean isVowel(String s) {
    return s.length() == 1 && "aeiou".indexOf(s.toLowerCase()) != -1;
  }

  /*
   * Returns true if its argument is a prime number.
   */
  public boolean isPrime(int n) {
    for (int d = 2; d <= Math.sqrt(n); d++) {
      if (n % d == 0) return false;
    }
    return n > 1;
  }

  public int countPrimes(int[] nums) {
    return (int) Arrays.stream(nums).filter(n -> isPrime(n)).count();
  }

  public int countVowels(String s) {
    return (int) s
      .codePoints()
      .mapToObj(ch -> Character.toString(ch))
      .filter(ch -> isVowel(ch))
      .count();
  }

  public int indexOfVowel(String s) {
    final List<String> list = s
      .codePoints()
      .mapToObj(ch -> Character.toString(ch))
      .filter(ch -> isVowel(ch))
      .toList();
    return list.size() != 0 ? s.indexOf(list.get(0)) : -1;
  }

  public String disemvowel(String s) {
    return s
      .codePoints()
      .mapToObj(ch -> Character.toString(ch))
      .filter(ch -> !isVowel(ch))
      .reduce("", (a, c) -> a + c);
  }

  public int countStartsWithVowel(String[] sArr) {
    return (int) Arrays.stream(sArr)
      .filter(s -> isVowel(s.substring(0, 1)))
      .count();
  }

  public int totalLength(String[] sArr) {
    return Arrays.stream(sArr)
      .mapToInt(str -> str.length())
      .reduce(0, (a, c) -> (a + c));
  }

  public int[] xs(String[] sArr) {
    return Arrays.stream(sArr).mapToInt(s -> s.indexOf("x")).toArray();
  }

  public int countByLength(String[] sArr, int n) {
    return (int) Arrays.stream(sArr).filter(s -> s.length() == n).count();
  }

  public String[] collectFourLetterWords(String[] sArr) {
    return Arrays.stream(sArr)
      .filter(s -> s.length() == 4)
      .toArray(String[]::new);
  }

  public String[] collectShouting(String[] sArr) {
    return Arrays.stream(sArr).map(s -> s.toUpperCase()).toArray(String[]::new);
  }

  //couldn't figure out what this has to do with
  //streams. seems more like a recursion problem.
  //the biggest similarity is that both can be solved
  //in one long line.
  public int hailstoneLength(int n) {
    //return 1+(n==1?0:hailstoneLength(n%2==0?n/2:3*n+1));
    return (
      1 +
      (int) Stream.iterate(n, k -> k % 2 == 0 ? k / 2 : 3 * k + 1)
        .takeWhile(k -> k != 1)
        .count()
    );
  }

  //this one feels the same as the last one.
  //again, putting both statements on the same
  //line to stay true to the spirit of streams.
  public int hailstoneMax(int n) {
    //if (n==1) return 1; return Math.max(n,hailstoneMax(n%2==0?n/2:3*n+1));
    return Stream.iterate(n, k -> k % 2 == 0 ? k / 2 : 3 * k + 1)
      .takeWhile(k -> k != 1)
      .reduce(1, (a, c) -> Math.max(a, c));
  }

  //as does this one

  public int[] hailstone(int n) {
    /*if (n==1) return new int[]{1};
    final int[] prev = hailstone(n%2==0?n/2:3*n+1);
    final int[] ints = new int[prev.length+1];
    ints[0] = n;
    System.arraycopy(prev,0,ints,1,prev.length);
    return ints;*/
    return IntStream.concat(
      Stream.iterate(n, k -> k % 2 == 0 ? k / 2 : 3 * k + 1)
        .takeWhile(k -> k != 1)
        .mapToInt(k -> k),
      Arrays.stream(new int[] { 1 })
    ).toArray();
  }

  //this seems like a much nicer way to deal with
  //the problem than the "pure" stream method
  //that's below this one. it still uses streams
  //for all the heavy lifting, and the methods
  //it uses are a lot simpler.
  //using a 3 parameter reduce (or collect,
  //though I haven't figured out how to use it
  //yet) is verbose when the third parameter
  //doesn't actually do anything.
  public int[] TlengthHistogram(String[] sArr) {
    final int[] ints = new int[11];
    Arrays.stream(sArr)
      .mapToInt(s -> s.length())
      .forEach(n -> ints[n < 10 ? n : 10]++);
    return ints;
  }

  //I tried to do this with collect, but
  //it gave me an error. I also tried to use
  //reduce with an intstream, but it seems like
  //the return type of reduce has to be the same
  //as the generic type of the stream.
  /*
  apparently, when the return type of reduce is
  different from the generic type of the stream, 
  reduce has to take 3 parameters instead of 2.
  also, intstream doesn't have a 3 parameter reduce
  method. it looks like the third parameter of the
  reduce method is meant for parallel processing, 
  similar to collect (just guessing, I'm not sure). 
  it's unclear what parallel 
  processing has to do with the return type of 
  the method itself, though. 

  */
  public int[] lengthHistogram(String[] sArr) {
    //return Arrays.stream(sArr).map(s->s.length()).collect(()->new int[11],(arr,n)->arr[n<10?n:10]++,(arr,other)->arr);

    return Arrays.stream(sArr)
      .parallel()
      .mapToInt(s -> s.length())
      .collect(
        () -> new int[11],
        (ints, n) -> ints[n < 10 ? n : 10]++,
        (apples, oranges) -> {
          for (int i=0; i<apples.length; i++) {
            apples[i]+=oranges[i];
          }
        }
      );
    //this was my attempt at using the 2 argument reduce.
    //it works but it's not the best way to do it.
    //more than anything, it seems like two argument reduce
    //is pretty stunted and has an unnecessary amount
    //of type safety, though maybe I'm missing the point
    //of that feature.
    //return Arrays.stream(sArr).map(s->new int[]{s.length()}).reduce(new int[11],(ints,n)->{ints[n[0]<10?n[0]:10]++; return ints;});
  }
}
