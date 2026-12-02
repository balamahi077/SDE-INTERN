package DSAVisualizePatterns;

import java.util.Arrays;

public class TrainMinumimPlatfrom {

    public static void main(String[] args)
    {

        int[] arrival = {1030, 1050, 1035, 1050, 1037 };
        int[] departure = {1045, 1055, 1040, 1100, 1058};

        // int[] arrival = {1030, 1050, 1035, 1050, 1037 };
        // int[] departure = {1045, 1045, 1045, 1045, 1045};


        int minPlatformCount = getMinPlatforms(arrival, departure);

        System.out.println("Minimun number of Platforms required is = "+ minPlatformCount);
        
    }

    public static int getMinPlatforms(int[] arrivalTimes, int[] departureTimes)
    {
        if(arrivalTimes == null || departureTimes == null || arrivalTimes.length != departureTimes.length )
        {
            System.out.println("Invalid input");
            return -1;
        }
        int maxPlatformOccupiedSoFor = 0;
        int currentPlatformOccupiedCount = 0;

        Arrays.sort(arrivalTimes);
        Arrays.sort(departureTimes);

        int arrivalIndex = 0;
        int departureIndex = 0;

        while(arrivalIndex < arrivalTimes.length)
        {
            System.out.println("Comparing arrival time "+ arrivalTimes[arrivalIndex] + 
            " departure time "+ departureTimes[departureIndex]);

            if(arrivalTimes[arrivalIndex] <= departureTimes[departureIndex])
            {
                currentPlatformOccupiedCount++;
                maxPlatformOccupiedSoFor = Math.max(currentPlatformOccupiedCount, maxPlatformOccupiedSoFor);
                
                System.out.println("one train arrived " + arrivalTimes[arrivalIndex] + " platformCount = " + currentPlatformOccupiedCount);

                arrivalIndex++;
            }
            else
            {
                if(currentPlatformOccupiedCount == 0)
                {
                    System.out.println("Invalid input - train is departing before it arrived");
                    return -1;
                }
                currentPlatformOccupiedCount--;

                System.out.println("One train departed " + departureTimes[departureIndex] + " platformCount = " + currentPlatformOccupiedCount);

                departureIndex++;
            }
        }


        return maxPlatformOccupiedSoFor;
    }
    
    
}
