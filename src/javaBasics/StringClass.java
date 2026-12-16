package javaBasics;

import java.lang.classfile.attribute.SourceDebugExtensionAttribute;
import java.util.HashMap;
import java.util.Map;

public class StringClass {
        public static void main(String[]	args)	{
            String a=new String("as");
            String b=new String("as");

            Map<String,Integer> map=new HashMap<>();
            map.put(a,10);
            map.put(b,20);
            System.out.println(map);

        }
    }


