import java.util.Arrays;

/**
 * ArrayMethods encapsulates an integer array and provides methods for counting, summing, averaging, searching, copying, and reversing
 *
 * @author Kamil Ahsan 
 * @version 1.0
 * @since 4/13/2026
 */
public class ArrayMethods
{
    private int[] myArray = {7, 8, 8, 3, 4, 9, 8, 7};



    public int count()
    {
        int count = 0;
        for (int value : myArray)
        {
            count++;
        }
        return count;
    }


    public int sum()
    {
        int total = 0;
        for (int value : myArray)
        {
            total += value;
        }
        return total;
    }


    public double average()
    {
        return (double) sum() / count();
    }


    public int findMax()
    {
        int max = myArray[0];
        for (int i = 1; i < myArray.length; i++)
        {
            if (myArray[i] > max)
            {
                max = myArray[i];
            }
        }
        return max;
    }


    public int findIndexOfMax()
    {
        int maxIndex = 0;
        for (int i = 1; i < myArray.length; i++)
        {
            if (myArray[i] > myArray[maxIndex])
            {
                maxIndex = i;
            }
        }
        return maxIndex;
    }


    public void print(int[] inArray)
    {
        System.out.print("{");
        for (int i = 0; i < inArray.length - 1; i++)
        {
            System.out.print(inArray[i] + ", ");
        }
        if (inArray.length > 0)
        {
            System.out.print(inArray[inArray.length - 1]);
        }
        System.out.println("}");
    }


    public int findLast(int key)
    {
        for (int i = myArray.length - 1; i >= 0; i--)
        {
            if (myArray[i] == key)
            {
                return i;
            }
        }
        return -1;
    }


    public int[] findAll(int key)
    {
        int occurrences = 0;
        for (int i = 0; i < myArray.length; i++)
        {
            if (myArray[i] == key)
            {
                occurrences++;
            }
        }

        int[] result = new int[occurrences];

        int slot = 0;
        for (int i = 0; i < myArray.length; i++)
        {
            if (myArray[i] == key)
            {
                result[slot] = i;
                slot++;
            }
        }

        return result;
    }


    public int[] getArray()
    {
        return myArray;
    }


    public int[] copyArray()
    {
        return Arrays.copyOf(myArray, myArray.length);
    }


    public int[] reverseArray(int[] inArray)
    {
        int[] newArray = new int[inArray.length];
        for (int i = 0; i < inArray.length; i++)
        {
            newArray[i] = inArray[inArray.length - 1 - i];
        }
        inArray = newArray;
        return inArray;
    }
}