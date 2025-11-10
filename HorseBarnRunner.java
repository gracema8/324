/*
 * Activity 3.2.4
 */
import java.util.ArrayList;

public class HorseBarnRunner
{
  public static void main(String[] args)
  {
    HorseBarn barn = new HorseBarn();
    ArrayList<Horse> barnSpaces = barn.getSpaces();
    
    for (Horse h : barnSpaces)
    {
      // if (h.getName().equals("Patches"))
      //   barnSpaces.remove(h);
      System.out.println(h);
    }

    // The error occurred because the program tried to remove an element from
    // the ArrayList while it was being traversed in an enhanced for loop
    // which changes the size of the list during iteration.

    // for (int i = 0; i < barnSpaces.size(); i++)
    // {
    //   Horse h = barnSpaces.get(i);
    //   if (h.getName().equals("Lady"))
    //   {
    //     System.out.println("Bye bye " + barnSpaces.remove(i));
    //   }
    //   if (h.getName().equals("Patches"))
    //   {
    //     System.out.println("Bye bye " + barnSpaces.remove(i));
    //   }
    // }

    int i = 0;
    while (i < barnSpaces.size())
    {
      Horse h = barnSpaces.get(i);
      if (h.getName().equals("Patches"))
      {
        System.out.println("Bye bye " + barnSpaces.remove(i));
      }
      else if (h.getName().equals("Lady"))
      {
        System.out.println("Bye bye " + barnSpaces.remove(i));
      }
      else
      {
        i++;
      }
    }

    System.out.println("\nHorses after removal:");
    for (Horse h : barnSpaces)
    {
      System.out.println(h);
    }
  }
}
