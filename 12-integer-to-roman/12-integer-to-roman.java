class Solution {
    public String intToRoman(int num) {
        StringBuilder romanValue = new StringBuilder();
        Map<Integer, String> numeralsMap = new LinkedHashMap<>();
        numeralsMap.put(1000, "M");
        numeralsMap.put(900, "CM");
        numeralsMap.put(500, "D");
        numeralsMap.put(400, "CD");
        numeralsMap.put(100, "C");
        numeralsMap.put(90, "XC");
        numeralsMap.put(50, "L");
        numeralsMap.put(40, "XL");
        numeralsMap.put(10, "X");
        numeralsMap.put(9, "IX");
        numeralsMap.put(5, "V");
        numeralsMap.put(4, "IV");
        numeralsMap.put(1, "I");
        
        
        for(Map.Entry<Integer, String> numeral : numeralsMap.entrySet()) {
            if(num == 0) {
                break;
            }
            
            int value = num / numeral.getKey();
            if(value > 0) {
                String romanNumeral = numeral.getValue();
                while(value > 0) {
                    romanValue.append(romanNumeral);
                    value--;
                }
                num = num % numeral.getKey();
            }
        }
        
        return romanValue.toString();
    }
}