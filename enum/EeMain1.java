enum EeMainLevel
{
    LOW,
    MEDIUM,
    HIGH
}
public class EeMain1
{
    public static void main(String[]args)
    {
        EeMainLevel myVar= EeMainLevel.MEDIUM;

        switch(myVar)
        {
            case LOW:
            System.out.println("LOW level");
            break;

            case MEDIUM:
            System.out.println("Medium level");
            break;

            case HIGH:
            System.out.println("High level");
            break;
        }
    }

    }
