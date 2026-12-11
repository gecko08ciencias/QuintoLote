//412. Fizz Buzz

class Solution {
    public List<String> fizzBuzz(int n) {
        List<String> resultado = new ArrayList<>();
        for(int i = 1; i <= n; i++){
            if(i % 3 == 0 && i%5 == 0){
                resultado.add("FizzBuzz");
            }
            else if(i%3 == 0){
                resultado.add("Fizz");
            }
            else if(i%5 == 0){
                resultado.add("Buzz");
            }else{ resultado.add(""+i);
            }
            
            

        }
        return resultado;
    }
}
