package loglens;
import java.util.Set;
/** Collects complete rows in their original chronological order, including hidden selections. */
final class LogSelection {
 interface Row {long id();String text();}
 static String collect(Iterable<? extends Row> rows,Set<Long> selected){
  StringBuilder out=new StringBuilder();
  for(Row row:rows)if(selected==null||selected.contains(row.id())){if(out.length()>0)out.append('\n');out.append(row.text());}
  return out.toString();
 }
 static boolean clipboardFits(String text){try{return text.getBytes("UTF-8").length<=512*1024;}catch(java.io.UnsupportedEncodingException impossible){return false;}}
}
