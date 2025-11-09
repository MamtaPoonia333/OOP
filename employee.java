public class employee {
    public String name;
    public int id;
    private int calculateCTC(int basic, int hra, int bonus) {
        return basic + hra + bonus;
    }
    class fullTimeEmployee {
        public int basic;
        public int hra;
        public int bonus;
        int ctc;
        public void setCtc() {
            ctc = calculateCTC(basic, hra, bonus);
        }
    }
    class partTimeEmployee {
        
           private int hourlyRate;
           private int hoursWorked;
           private int ctc;
           public void setCtc() {
               ctc = calculateCTC(hourlyRate * hoursWorked, 0, 0);
           }

       }

   }

