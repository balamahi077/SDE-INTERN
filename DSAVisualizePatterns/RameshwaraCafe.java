package DSAVisualizePatterns;

public class RameshwaraCafe {
    
    public static void main(String[] args) {

        int personEntryTime[] = {0600, 0600, 0600, 0601, 0601, 0615, 0616, 0616, 0617, 0617};

        System.out.println(getSeatingArragementRequired(personEntryTime));
        
    }

    public static int getSeatingArragementRequired(int[] personEntryTime)
    {
        int maxSeatingArragementSoFor = 0;
        int currentSeatingArragement = 0;

        int noOfItemOrderd = 0;
        int toCompleteFoodTime = 010;

        int arrivalTimeIndex = 0;
        int singlePerson = arrivalTimeIndex; 
        while(arrivalTimeIndex < personEntryTime.length)
        {
            if(personEntryTime[singlePerson] == personEntryTime[arrivalTimeIndex++])
            {
                singlePerson++;
                
            }
            else
            {
                break;
            }
            arrivalTimeIndex++;
        }
        arrivalTimeIndex = singlePerson +1;

        


        return maxSeatingArragementSoFor;
    }


}
