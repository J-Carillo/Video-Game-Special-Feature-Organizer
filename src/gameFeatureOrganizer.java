import java.util.ArrayList;
import java.util.Comparator;
import java.util.Random;
import java.util.Scanner;

class VideoGame
{
    protected String title;
    protected String platform;
    protected double rating;
    protected int yearReleased;

    public VideoGame()
    {
        this("", "", 0.0, 0);
    }

    public VideoGame(String title, String platform, double rating,
                     int yearReleased)
    {
        this.title = title;
        this.platform = platform;
        this.rating = rating;
        this.yearReleased = yearReleased;
    }

    public String getTitle()
    {
        return title;
    }

    public String getPlatform()
    {
        return platform;
    }

    public double getRating()
    {
        return rating;
    }

    public int getYear()
    {
        return yearReleased;
    }

    public void setTitle(String title)
    {
        this.title = title;
    }

    public void setPlatform(String platform)
    {
        this.platform = platform;
    }

    public void setRating(double rating)
    {
        this.rating = rating;
    }

    public void setYearReleased(int yearReleased)
    {
        this.yearReleased = yearReleased;
    }

    public String playGame()
    {
        return "You are now starting a video game!";
    }

    @Override
    public String toString()
    {
        return "Title: " + title
                + "\nPlatform: " + platform
                + "\nRating: " + rating
                + "\nYear Released: " + yearReleased;
    }
}


class SportsGame extends VideoGame
{
    protected String sport;

    public SportsGame()
    {
        super();
        sport = "";
    }

    public SportsGame(String title, String platform, double rating,
                      int yearReleased, String sport)
    {
        super(title, platform, rating, yearReleased);
        this.sport = sport;
    }

    public String getSport()
    {
        return sport;
    }

    public void setSport(String sport)
    {
        this.sport = sport;
    }

    @Override
    public String playGame()
    {
        return "You are now starting a sports game!";
    }

    @Override
    public String toString()
    {
        return super.toString() + "\nSport: " + sport;
    }
}


class NBA2K extends SportsGame
{
    protected int myPlayerRating;
    protected String myPlayerTeam;
    protected String gameMode;

    public NBA2K()
    {
        super();
        myPlayerRating = 0;
        myPlayerTeam = "";
        gameMode = "";
    }

    public NBA2K(String title, String platform, double rating,
                 int yearReleased, String sport, int myPlayerRating,
                 String myPlayerTeam, String gameMode)
    {
        super(title, platform, rating, yearReleased, sport);
        this.myPlayerRating = myPlayerRating;
        this.myPlayerTeam = myPlayerTeam;
        this.gameMode = gameMode;
    }

    public int getMyPlayerRating()
    {
        return myPlayerRating;
    }

    public void setMyPlayerRating(int myPlayerRating)
    {
        this.myPlayerRating = myPlayerRating;
    }

    public String getMyPlayerTeam()
    {
        return myPlayerTeam;
    }

    public void setMyPlayerTeam(String myPlayerTeam)
    {
        this.myPlayerTeam = myPlayerTeam;
    }

    public String getGameMode()
    {
        return gameMode;
    }

    public void setGameMode(String gameMode)
    {
        this.gameMode = gameMode;
    }

    @Override
    public String playGame()
    {
        return "This is information about NBA2K26 and your MyPlayer "
                + "in MyCareer Mode!";
    }

    @Override
    public String toString()
    {
        return super.toString()
                + "\nMyPlayer Rating: " + myPlayerRating
                + "\nMyPlayer Team: " + myPlayerTeam
                + "\nGame Mode: " + gameMode;
    }
}


class Madden extends SportsGame
{
    protected int teamChemistry;
    protected int offenseRating;
    protected int defenseRating;
    protected int specialTeamsRating;
    protected String gameMode;

    public Madden()
    {
        super();
        teamChemistry = 0;
        offenseRating = 0;
        defenseRating = 0;
        specialTeamsRating = 0;
        gameMode = "";
    }

    public Madden(String title, String platform, double rating,
                  int yearReleased, String sport, int teamChemistry,
                  int offenseRating, int defenseRating,
                  int specialTeamsRating, String gameMode)
    {
        super(title, platform, rating, yearReleased, sport);
        this.teamChemistry = teamChemistry;
        this.offenseRating = offenseRating;
        this.defenseRating = defenseRating;
        this.specialTeamsRating = specialTeamsRating;
        this.gameMode = gameMode;
    }

    public int getTeamChemistry()
    {
        return teamChemistry;
    }

    public void setTeamChemistry(int teamChemistry)
    {
        this.teamChemistry = teamChemistry;
    }

    public int getTeamOffenseRating()
    {
        return offenseRating;
    }

    public void setTeamOffenseRating(int offenseRating)
    {
        this.offenseRating = offenseRating;
    }

    public int getTeamDefenseRating()
    {
        return defenseRating;
    }

    public void setTeamDefenseRating(int defenseRating)
    {
        this.defenseRating = defenseRating;
    }

    public int getTeamSpecialTeamsRating()
    {
        return specialTeamsRating;
    }

    public void setTeamSpecialTeamsRating(int specialTeamsRating)
    {
        this.specialTeamsRating = specialTeamsRating;
    }

    public String getGameMode()
    {
        return gameMode;
    }

    public void setGameMode(String gameMode)
    {
        this.gameMode = gameMode;
    }

    @Override
    public String playGame()
    {
        return "These are fun facts about Madden 26 and information "
                + "about your team in Franchise Mode!";
    }

    @Override
    public String toString()
    {
        return super.toString()
                + "\nTeam Chemistry: " + teamChemistry
                + "\nTeam Offense Rating: " + offenseRating
                + "\nTeam Defense Rating: " + defenseRating
                + "\nTeam Special Teams Rating: " + specialTeamsRating
                + "\nGame Mode: " + gameMode;
    }
}


class CombatGame extends VideoGame
{
    protected String gameMode;

    public CombatGame()
    {
        super();
        gameMode = "";
    }

    public CombatGame(String title, String platform, double rating,
                      int yearReleased, String gameMode)
    {
        super(title, platform, rating, yearReleased);
        this.gameMode = gameMode;
    }

    public String getGameMode()
    {
        return gameMode;
    }

    public void setGameMode(String gameMode)
    {
        this.gameMode = gameMode;
    }

    @Override
    public String playGame()
    {
        return "You are now entering a combat game!";
    }

    @Override
    public String toString()
    {
        return super.toString() + "\nGame Mode: " + gameMode;
    }
}


class Fortnite extends CombatGame
{
    protected int battlePassLvl;
    protected String skinName;
    protected String emoteName;
    protected String poi;

    public Fortnite()
    {
        super();
        battlePassLvl = 0;
        skinName = "";
        emoteName = "";
        poi = "";
    }

    public Fortnite(String title, String platform, double rating,
                    int yearReleased, String gameMode, int battlePassLvl,
                    String skinName, String emoteName, String poi)
    {
        super(title, platform, rating, yearReleased, gameMode);
        this.battlePassLvl = battlePassLvl;
        this.skinName = skinName;
        this.emoteName = emoteName;
        this.poi = poi;
    }

    public int getBattlePassLvl()
    {
        return battlePassLvl;
    }

    public void setBattlePassLvl(int battlePassLvl)
    {
        this.battlePassLvl = battlePassLvl;
    }

    public String getSkinName()
    {
        return skinName;
    }

    public void setSkinName(String skinName)
    {
        this.skinName = skinName;
    }

    public String getEmote()
    {
        return emoteName;
    }

    public void setEmote(String emoteName)
    {
        this.emoteName = emoteName;
    }

    public String getPOI()
    {
        return poi;
    }

    public void setPOI(String poi)
    {
        this.poi = poi;
    }

    @Override
    public String playGame()
    {
        return "This is information about Fortnite, your Battle Pass "
                + "level, cosmetics, and a main point of interest!";
    }

    @Override
    public String toString()
    {
        return super.toString()
                + "\nBattle Pass Level: " + battlePassLvl
                + "\nSkin Name: " + skinName
                + "\nEmote Name: " + emoteName
                + "\nMain POI: " + poi;
    }
}


class Valorant extends CombatGame
{
    protected String agentName;
    protected String signatureAbility;
    protected String ultimateAbility;
    protected String weaponName;

    public Valorant()
    {
        super();
        agentName = "";
        signatureAbility = "";
        ultimateAbility = "";
        weaponName = "";
    }

    public Valorant(String title, String platform, double rating,
                    int yearReleased, String gameMode, String agentName,
                    String signatureAbility, String ultimateAbility,
                    String weaponName)
    {
        super(title, platform, rating, yearReleased, gameMode);
        this.agentName = agentName;
        this.signatureAbility = signatureAbility;
        this.ultimateAbility = ultimateAbility;
        this.weaponName = weaponName;
    }

    public String getAgentName()
    {
        return agentName;
    }

    public void setAgentName(String agentName)
    {
        this.agentName = agentName;
    }

    public String getAgentAbility()
    {
        return signatureAbility;
    }

    public void setAgentAbility(String signatureAbility)
    {
        this.signatureAbility = signatureAbility;
    }

    public String getUltimateAbility()
    {
        return ultimateAbility;
    }

    public void setUltimateAbility(String ultimateAbility)
    {
        this.ultimateAbility = ultimateAbility;
    }

    public String getWeaponName()
    {
        return weaponName;
    }

    public void setWeaponName(String weaponName)
    {
        this.weaponName = weaponName;
    }

    @Override
    public String playGame()
    {
        return "These are fun facts about Valorant and information "
                + "about your agent in Competitive Mode!";
    }

    @Override
    public String toString()
    {
        return super.toString()
                + "\nAgent Name: " + agentName
                + "\nAgent Signature Ability: " + signatureAbility
                + "\nAgent Ultimate Ability: " + ultimateAbility
                + "\nWeapon Name: " + weaponName;
    }
}


public class gameFeatureOrganizer
{
    public static void displayAllGames(ArrayList<VideoGame> games)
    {
        System.out.println("\nVIDEO GAME LIST");
        System.out.println("------------------------------");

        for (VideoGame game : games)
        {
            System.out.println(game);
            System.out.println(game.playGame());
            System.out.println("------------------------------");
        }
    }


    public static void searchGameByTitle(
            ArrayList<VideoGame> games,
            String searchTitle)
    {
        boolean gameFound = false;

        for (VideoGame game : games)
        {
            if (game.getTitle().equalsIgnoreCase(searchTitle.trim()))
            {
                System.out.println("\nGAME FOUND");
                System.out.println("------------------------------");
                System.out.println(game);
                System.out.println(game.playGame());

                gameFound = true;
                break;
            }
        }

        if (!gameFound)
        {
            System.out.println(
                    "\nNo game named \"" + searchTitle + "\" was found."
            );
        }
    }


    public static void displayGamesByRating(
            ArrayList<VideoGame> games)
    {
        ArrayList<VideoGame> sortedGames =
                new ArrayList<VideoGame>(games);

        sortedGames.sort(
                Comparator.comparingDouble(
                        VideoGame::getRating
                ).reversed()
        );

        System.out.println("\nGAMES SORTED BY RATING");
        System.out.println("------------------------------");

        for (int i = 0; i < sortedGames.size(); i++)
        {
            VideoGame game = sortedGames.get(i);

            System.out.println(
                    (i + 1) + ". " + game.getTitle()
                            + " | Rating: " + game.getRating()
            );
        }
    }


    public static void displayRandomUpdates(
            ArrayList<VideoGame> games,
            Random random)
    {
        String[] messages =
        {
            "Double XP Week!",
            "New Season Released!",
            "Special Event Active!",
            "Limited-Time Rewards!",
            "Free Gifts in the Item Store!"
        };

        System.out.println("\nGAME NEWS & UPDATES");
        System.out.println("------------------------------");

        for (VideoGame game : games)
        {
            int updateIndex = random.nextInt(messages.length);

            System.out.println(
                    game.getTitle() + ": " + messages[updateIndex]
            );
        }
    }


    public static void displaySpecialRatings(
            ArrayList<VideoGame> games,
            Random random)
    {
        System.out.println("\nSPECIAL GAME RATINGS");
        System.out.println("------------------------------");

        for (VideoGame game : games)
        {
            double updatedRating =
                    game.getRating() + random.nextInt(6) / 10.0;

            updatedRating = Math.min(updatedRating, 10.0);
            updatedRating =
                    Math.round(updatedRating * 10.0) / 10.0;

            if (updatedRating == game.getRating())
            {
                System.out.println(
                        game.getTitle()
                                + " still has the same rating of "
                                + game.getRating() + "."
                );
            }
            else
            {
                System.out.println(
                        game.getTitle()
                                + " normally has a rating of "
                                + game.getRating()
                                + ", but its updated rating is "
                                + updatedRating + "."
                );
            }
        }
    }


    public static int readMenuChoice(Scanner input)
    {
        while (true)
        {
            System.out.print("Choose an option (1-6): ");
            String response = input.nextLine().trim();

            try
            {
                int choice = Integer.parseInt(response);

                if (choice >= 1 && choice <= 6)
                {
                    return choice;
                }
            }
            catch (NumberFormatException ignored)
            {
                // The error message below handles invalid input.
            }

            System.out.println(
                    "Please enter a number from 1 to 6."
            );
        }
    }


    public static void main(String[] args)
    {
        ArrayList<VideoGame> gameDescription =
                new ArrayList<VideoGame>();

        gameDescription.add(
                new NBA2K(
                        "NBA2K26",
                        "PS5",
                        9.2,
                        2026,
                        "Basketball",
                        93,
                        "Los Angeles Lakers",
                        "MyCareer Player Game Mode"
                )
        );

        gameDescription.add(
                new Madden(
                        "Madden26",
                        "Xbox",
                        8.7,
                        2026,
                        "Football",
                        85,
                        90,
                        88,
                        84,
                        "Team Franchise Game Mode"
                )
        );

        gameDescription.add(
                new Fortnite(
                        "Fortnite",
                        "PC",
                        9.0,
                        2017,
                        "Battle Royale",
                        100,
                        "Renegade Raider",
                        "Toosie Slide",
                        "Pleasant Park"
                )
        );

        gameDescription.add(
                new Valorant(
                        "Valorant",
                        "PC",
                        8.9,
                        2020,
                        "Competitive",
                        "Jett",
                        "Tailwind Dash",
                        "Blade Storm",
                        "Vandal"
                )
        );

        Scanner input = new Scanner(System.in);
        Random random = new Random();
        boolean programRunning = true;

        System.out.println(
                "================================"
        );
        System.out.println(
                "   VIDEO GAME MANAGEMENT SYSTEM"
        );
        System.out.println(
                "================================"
        );

        while (programRunning)
        {
            System.out.println("\nMAIN MENU");
            System.out.println("1. View all games");
            System.out.println("2. Search for a game by title");
            System.out.println("3. Sort games by rating");
            System.out.println(
                    "4. Generate game news and updates"
            );
            System.out.println(
                    "5. Generate special game ratings"
            );
            System.out.println("6. Exit");

            int choice = readMenuChoice(input);

            switch (choice)
            {
                case 1:
                    displayAllGames(gameDescription);
                    break;

                case 2:
                    System.out.print(
                            "Enter the exact title of a game: "
                    );

                    String searchTitle = input.nextLine();

                    searchGameByTitle(
                            gameDescription,
                            searchTitle
                    );
                    break;

                case 3:
                    displayGamesByRating(gameDescription);
                    break;

                case 4:
                    displayRandomUpdates(
                            gameDescription,
                            random
                    );
                    break;

                case 5:
                    displaySpecialRatings(
                            gameDescription,
                            random
                    );
                    break;

                case 6:
                    programRunning = false;

                    System.out.println(
                            "\nThank you for using the "
                                    + "Video Game Management System!"
                    );
                    break;

                default:
                    break;
            }
        }

        input.close();
    }
}