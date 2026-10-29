
class StringBuiltMethod {

    public static void main(String[] args) {

        String str = "Kodnest Technogies";
        System.out.println(str.length());
        System.out.println(str.toLowerCase());
        System.out.println(str.toUpperCase());
        System.out.println(str.charAt(3));
        System.out.println(str.contains("Kod"));
        String s2 = "";
        System.out.println(s2.isBlank());
        System.out.println(s2.isEmpty());
        System.out.println(s2.isBlank());
        String s4 = "Sushma";
        System.out.println(s4.isEmpty());
        System.out.println(str.startsWith("Kod"));
        System.out.println(str.endsWith("es"));
        System.out.println(str.substring(5));
        System.out.println(str.indexOf('T'));
        System.out.println(str.replace("Kodnest", "KDNEST"));

    }
}
