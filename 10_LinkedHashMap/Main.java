import java.util.LinkedHashMap;
public class Main{
    public static void main(String[] args){
        LinkedHashMap<String,String> cities=new LinkedHashMap<String,String>();
        cities.put("england","london");
        cities.put("India","delhi");
        cities.put("australia","wien");
        cities.put("usa ","washington");
        cities.put("canada","toronto");
        cities.put("canada","toronto");
        System.out.println(cities);
        System.out.println(cities.size());
        
        System.out.println(cities.get("India"));
        
        System.out.println(cities.remove("toronto"));
        System.out.println(cities.remove("canada"));
        
        System.out.println(cities);
        System.out.println(cities.size());
        
        for(String i:cities.keySet()){
            System.out.println("keys: "+i);
        }
        for(String i:cities.values()){
            System.out.println("values: "+ i);
        }
        for(String i:cities.keySet()){
            System.out.println("key: "+i+ " value: "+ cities.get(i));
        }
        
        LinkedHashMap<String,Integer> people=new LinkedHashMap<String, Integer>();
        people.put("john",32);
        people.put("steve",64);
        people.put("angie",25);
        System.out.println(people+" size: "+people.size());
        System.out.println(people.get("john"));
        for(String i:people.keySet()){
            System.out.println("key/name: "+i+" value/age: "+people.get(i));
        }
        
    }
}