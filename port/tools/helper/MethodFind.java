import java.lang.reflect.*;
public class MethodFind {
  public static void main(String[] a) throws Exception {
    java.io.BufferedReader r=new java.io.BufferedReader(new java.io.InputStreamReader(System.in));
    String line;
    while((line=r.readLine())!=null){
      line=line.trim(); if(line.isEmpty()) continue;
      String[] p=line.split("\\|");
      String cls=p[0], meth=p[1]; int n=Integer.parseInt(p[2]);
      String res="NO";
      try{
        Class<?> c=Class.forName(cls);
        for(Method m:c.getMethods()){ if(m.getName().equals(meth)&&(n<0||m.getParameterCount()==n)){res="OK "+m;break;} }
        if(res.equals("NO")) for(Method m:c.getDeclaredMethods()){ if(m.getName().equals(meth)&&(n<0||m.getParameterCount()==n)){res="OK "+m;break;} }
      }catch(Throwable t){res="NO";}
      System.out.println(cls+"|"+meth+"|"+res);
    }
  }
}
