import java.lang.reflect.*;
import java.util.*;
import java.io.*;

public class SamArity {
    static String samSig(Class<?> c) throws Exception {
        Method sam = null; int count = 0; Set<String> seen = new HashSet<>();
        for (Method m : c.getMethods()) {
            if (Modifier.isStatic(m.getModifiers())) continue;
            if (m.getDeclaringClass() == Object.class) continue;
            if (!Modifier.isAbstract(m.getModifiers())) continue;
            if (m.isBridge() || m.isSynthetic()) continue;
            String sig = m.getName() + Arrays.toString(m.getParameterTypes());
            if (!seen.add(sig)) continue;
            count++; sam = m;
        }
        return count == 1 ? String.valueOf(sam.getParameterCount()) : "-1";
    }
    public static void main(String[] a) throws Exception {
        BufferedReader r = new BufferedReader(new InputStreamReader(System.in));
        String line;
        while ((line = r.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) continue;
            try {
                Class<?> c = Class.forName(line, false, SamArity.class.getClassLoader());
                System.out.println(line + "\t" + samSig(c));
            } catch (Throwable t) {
                System.out.println(line + "\tERR");
            }
        }
    }
}
