package loglens;
import java.util.*;
public class LogSelectionTest {
 static final class R implements LogSelection.Row {long id;String text;R(long i,String t){id=i;text=t;}public long id(){return id;}public String text(){return text;}}
 static void check(boolean ok){if(!ok)throw new AssertionError();}
 public static void main(String[] args){List<R> rows=Arrays.asList(new R(1,"first"),new R(2,"second"),new R(3,"third"));Set<Long> picked=new HashSet<>(Arrays.asList(3L,1L,99L));check(LogSelection.collect(rows,picked).equals("first\nthird"));check(LogSelection.collect(rows,null).equals("first\nsecond\nthird"));check(LogSelection.collect(rows,Collections.<Long>emptySet()).isEmpty());check(LogSelection.collect(Arrays.asList(rows.get(1)),picked).isEmpty());check(LogSelection.clipboardFits("🟣".repeat(131072)));check(!LogSelection.clipboardFits("🟣".repeat(131073)));System.out.println("Selection ordering, filtering and clipboard bounds passed");}
}
