
    public class AUTMath {

        public static int sum(int num1, int num2) {
            return num1 + num2;
        }

        public static int subtract(int num1, int num2) {
            int result = num1 - num2;
            return result;
        }

        public static int multiply(int num1, int num2) {

            int result = 0;

            if(num2 < 0 && num1 < 0)
            {
                for (int i = 0 ; i < Math.abs(num2); i++){
                    result += Math.abs(num1);
                }
                return result ;
            }

            if(num2 < 0 && num1 > 0)
            {
                for (int i = 0 ; i < Math.abs(num2) ; i++){
                    result += num1;
                }
                return result * -1 ;
            }

            if(num2 > 0 && num1 < 0)
            {
                for (int i = 0; i < num2; i++) {
                    result += num1;
                }
                return result;
            }

            for (int i = 0; i < num2; i++) {
                result += num1;
            }
            return result;

        }

        public static int divide(int num1, int num2) {
            if(num2 == 0) return -1;
            return num1 / num2;
        }

        public static int factorial(int number) {

            if (number < 0) return -1;

            if (number == 0) {
                return 1;
            } else {
                return number * factorial(number - 1);
            }
        }

        public static int pow(int base, int power) {

            if (power < 0) return -1;

            if (base == 0 && power == 0) {
                System.out.println("0^0 in not defined");
                return -1;
            }
            if (power == 0) return 1;
            if (base == 0 ) return 0;

            return base * pow(base , power-1);
        }
    }
