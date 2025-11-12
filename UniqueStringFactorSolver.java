import java.util.*;
public class UniqueStringFactorSolver {
static class Result {
int partsUsed;
int totalCost;

Result(int parts, int cost) {
this.partsUsed = parts;
this.totalCost = cost;
}
}
public static void main(String[] args) {
Scanner sc = new Scanner(System.in) ;
String target = sc.nextLine().trim();
String source = sc.nextLine().trim();
int costS = sc.nextInt();
int costR = sc.nextInt();
int finalCost = computeMinCost( target, source, costS, costR);
System.out.println(finalCost == -1 ? "Impossible" : finalCost);
}
private static int computeMinCost(String target, String source, int sCost, int rCost) {
int len =target.length();
Result[] dp = new Result[len + 1];
dp[0] = new Result(0, 0);
Set<String> sourceChunks = extractSubStrings(source);
Set<String> reverseChunks = extractSubstring(new StringBuilder(source).reverse().toString());
for(int i = 1; i<= len; i++) {
for(int j = 0; j < i; j++) {
String segment = target.substring(j, i);
if (sourceChunks.contains(segment) && dp[j] !=null) {
Result possible = new Result(dp[j].partsUsed + 1, dp[j].totalCost + sCost);
dp[i] = selectBetter(dp[i], possible);
}
}
}
return dp[len] !=null ? dp[len].totalCost : -1;
}
private static Set<String> extractSubStrings(String base) {
Set<String> result = new HashSet<>();
for(int i = 0; i < base.length(); i++) {
for(int j = i+1; j<=base.length(); j++) {
result.add(base.substring(i, j));
}
}
retrun result;
}
private static Result selecBetter(Result current, Result candidate) {
if (current == null) return candidate;
(candidate.partsUsed < current.partsUsed) return candidate;
if (candidate.partsUsed == current.partsUsed && candidate.totalCost < current.totalCost) return candidate;
return current;
}
}
