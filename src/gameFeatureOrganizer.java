import java.util.ArrayList;
import java.util.Random;

class VideoGame
{
    protected String title;
    protected String platform;
    protected double rating;
    protected int yearReleased;
    

    public VideoGame()
    {
        title = "";
        platform = "";
        rating = 0.0;
        yearReleased = 0; 
    }

    VideoGame(String title, String platform, double rating, int yearReleased)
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

    public String toString()
    {
        return "Title: " + title + "\nPlatform: " + platform +
        "\nRating: " + rating + "\nYear Released: " + yearReleased;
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

        public SportsGame(String title, String platform, double rating, int yearReleased, String sport)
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

        
        public String playGame()
        {
            return "You are now starting a sports game!";
        }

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

        public NBA2K(String title, String platform, double rating, int yearReleased, String sport, int myPlayerRating, String myPlayerTeam, String gameMode)
        {
            super(title,platform,rating,yearReleased,sport);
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

        public void setMode(String gameMode)
        {
            this.gameMode = gameMode;
        }

        public String playGame()
        {
            return "This is information about NBA2K26 and your MyPlayer in MyCareer Mode!";
        }

        public String toString()
        {
            return super.toString() + "\nMyPlayer Rating: " + myPlayerRating + "\nMyPlayer Team: " + myPlayerTeam + "\nGame Mode: " + gameMode;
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

        public Madden(String title, String platform, double rating, int yearReleased, String sport, int teamChemistry, 
        int offense, int defense, int specialTeams, String gameMode)
        {
            super(title, platform, rating, yearReleased, sport);
            this.teamChemistry = teamChemistry;
            this.offenseRating = offense;
            this.defenseRating = defense;
            this.specialTeamsRating = specialTeams;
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

        public void setTeamOffenseRating(int offense)
        {
            this.offenseRating = offense;
        }


        public int getTeamDefenseRating()
        {
            return defenseRating;
        }

        public void setTeamDefenseRating(int defense)
        {
            this.defenseRating = defense;
        }

        public int getTeamSpecialTeamsRating()
        {
            return specialTeamsRating;
        }

        public void setTeamSpecialTeamsRating(int specialTeams)
        {
            this.specialTeamsRating = specialTeams;
        }
        
        public String getGameMode()
        {
            return gameMode;
        }

        public void setGameMode(String gameMode)
        {
            this.gameMode = gameMode;
        }

        public String playGame()
        {
            return "These are fun facts about Madden 26 and information about your Team in Franchise Game Mode!";
        }

        public String toString()
        {
            return super.toString() + "\nTeam Chemistry: " + teamChemistry + "\nTeam Offense Rating: " + offenseRating +
            "\nTeam Defense Rating: " + defenseRating + "\nTeam Special Teams Rating: " + specialTeamsRating + "\nGame Mode: " + gameMode;
        }
    }


    class CombatGame extends VideoGame
    {
        protected String gameMode; //Battle Royale or Competitive Game Mode

        public CombatGame()
        {
            super();
            gameMode = "";
        }

        public CombatGame(String title, String platform, double rating, int yearReleased, String gameMode)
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

        
        public String playGame()
        {
            return "You are now entering a combat game!";
        }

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
        protected String POI;

        public Fortnite()
        {
            super();
            battlePassLvl = 0;
            skinName = "";
            emoteName = "";
            POI = "";

        }

        public Fortnite(String title, String platform, double rating, int yearReleased, String gameMode, int battlePassLvl, String skinName, 
            String emoteName, String POI)
        {
            super(title, platform, rating, yearReleased, gameMode);
            this.battlePassLvl = battlePassLvl;
            this.skinName = skinName;
            this.emoteName = emoteName;
            this.POI = POI;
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

        public void setEmote(String emote)
        {
            this.emoteName = emote;
        }

        public String getPOI()
        {
            return POI;
        }

        public void setPOI(String POI)
        {
            this.POI = POI;
        }

        public String playGame()
        {
            return "This is information about Fortnite, your battle pass level, and your battle pass skin, emote, and a main POI on the season map!";
        }

        public String toString()
        {
            return super.toString() +  "\nYour Battle Pass Level is: " + battlePassLvl + "\nSkin Name: " + skinName + "\nEmote Name: " + emoteName + 
            "\nMain POI: " + POI;
        }
    }


    class Valorant extends CombatGame
    {
        protected String agentName;
        protected String SignatureAbility;
        protected String UltimateAbility;
        protected String weaponName;

        public Valorant()
        {
            super();
            agentName = "";
            SignatureAbility = "";
            weaponName = "";
            UltimateAbility = "";
        }

        public Valorant(String title, String platform, double rating, int yearReleased, String gameMode, String agentName, String SignatureAbility, 
            String UltimateAbility, 
            String weaponName)
        {
            super(title, platform, rating, yearReleased, gameMode);
            this.agentName = agentName;
            this.SignatureAbility = SignatureAbility;
            this.UltimateAbility = UltimateAbility;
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
            return SignatureAbility;
        }

        public void setAgentAbility(String SignatureAbility) 
        {
            this.SignatureAbility = SignatureAbility;
        }

        public String getUltimateAbility()
        {
            return UltimateAbility;
        }

        public void setUltimateAbility(String UltimateAbility)
        {
            this.UltimateAbility = UltimateAbility;
        }

        public String getWeaponName()
        {
            return weaponName;
        }

        public void setWeaponName(String weaponName)
        {
            this.weaponName = weaponName;
        }

        public String playGame()
        {
            return "Fun facts about Valorant and information about your agent and ability in Team Competitive Mode!";
        }

        public String toString()
        {
            return super.toString() + "\nAgent Name: " + agentName + "\nAgent Signature Ability: " + SignatureAbility + "\nAgent Ultimate Ability: " + 
            UltimateAbility + "\nWeapon Name: " + weaponName;
        }
    }

public class gameFeatureOrganizer
{

    public static void main(String[]args)
    {

        ArrayList<VideoGame> gameDescription = new ArrayList<VideoGame>();

        gameDescription.add(new NBA2K("NBA2K26", "PS5", 9.2, 2026, "Basketball",
        93, "Los Angeles Lakers", "MyCareer Player Game Mode"));

        gameDescription.add(new Madden("Madden26", "Xbox", 8.7, 2026, "Football",
        85, 90, 88, 84, "Team Franchise Game Mode"));

        gameDescription.add(new Fortnite("Fortnite", "PC", 9.0, 2017, "Battle Royale",
        100, "Renegade Raider", "Toosie Slide", "Pleasant Park"));

        gameDescription.add(new Valorant("Valorant", "PC", 8.9, 2020, "Competitive",
        "Jett", "Tailwind Dash", "Blade Storm", "Vandal"));


        System.out.println("VIDEO GAME LIST");
        System.out.println("-------------------------");

        for(VideoGame g : gameDescription)
        {
            System.out.println(g);
            System.out.println(g.playGame());
            System.out.println("-------------------------");
        }


        //SPECIAL GAMES UPDATES AND RATING BOOSTER EXTRA CREDIT FEATURE 
        Random updates = new Random();

        String[] messages = {
            "Double XP Week!", "New Season Released!", "Special Event Active!", 
            "Limited Time Rewards!", "Free Gifts in the Item Store!"
        };

        System.out.println("\nGAME NEWS & UPDATES");
        System.out.println("-----------------------------");

        for(VideoGame g : gameDescription)
        {
            int updatesIndex = updates.nextInt(messages.length);
            System.out.println(g.getTitle() + ": " + messages[updatesIndex]); 
        }


        System.out.println("\nSPECIAL GAME RATINGS");
        System.out.println("------------------------------");

        for(VideoGame g : gameDescription)
        {
            double updatedRating = g.getRating() + (updates.nextInt(6)/10.0);
            updatedRating = Math.round(updatedRating * 10.0) / 10.0;

            if(updatedRating == g.getRating())
            {
                System.out.println("After a reevaluation of the game after updates, " + g.getTitle() + " still has the same rating of " + g.getRating());
            }

            else if(updatedRating > g.getRating())
            {
                System.out.println(g.getTitle() + " normally has a rating of " + g.getRating() +
                ", but after a reevaluation of the game after updates and special rewards, its rating increases to "
                + updatedRating);
            }
           
        }
    }



}  
   
        
    
    