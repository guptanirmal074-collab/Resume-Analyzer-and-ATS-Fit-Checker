package in.nirmalsa.util;
import java.util.*;
import java.util.regex.Pattern;
public final class KeywordUtil {
 private KeywordUtil(){}
 private static final List<String> SKILLS=List.of("java","spring boot","spring security","mysql","sql","python","react","javascript","typescript","html","css","rest api","git","docker","aws","azure","kubernetes","microservices","junit","testing","agile","communication","leadership","problem solving","data structures","algorithms","mongodb","node.js","machine learning","nlp","excel");
 public static List<String> find(String text){String lower=text.toLowerCase(Locale.ROOT);return SKILLS.stream().filter(x->Pattern.compile("(?<![a-z0-9])"+Pattern.quote(x)+"(?![a-z0-9])").matcher(lower).find()).toList();}
}
