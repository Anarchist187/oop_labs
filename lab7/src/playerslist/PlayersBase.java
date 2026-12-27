package playerslist;

public class PlayersBase
{

    private static final String[] PLAYERS = new String[]
    {
        "Иванов", "Сычев", "Месси", "Пеле",
        "Давыдов", "Соколов", "Джордан", "Васильев",
        "Блохин", "Семенов", "Коби Брайант"
    };

    public static String[] getPlayers()
    {
        return PLAYERS;
    }
}