# FutSim - Final UML

```mermaid
classDiagram
    class Player {
        -int age
        -String continent
        -String position
        -int rating
        -double marketValue
        -Club currentClub
        -CareerStats stats
        -PositionProfile profile
        -ArrayList~Club~ careerHistory
        -int peakRating
        -double peakMarketValue
        -double highestTransferFee
        -double totalTransferFees
        +Player(String continent, String position)
        +getAge() int
        +getContinent() String
        +getPosition() String
        +getRating() int
        +getMarketValue() double
        +getCurrentClub() Club
        +getStats() CareerStats
        +getProfile() PositionProfile
        +getCareerHistory() ArrayList~Club~
        +getPeakRating() int
        +getPeakMarketValue() double
        +getHighestTransferFee() double
        +getTotalTransferFees() double
        +setProfile(PositionProfile profile) void
        +setMarketValue(double marketValue) void
        +setCurrentClub(Club club) void
        +increaseAge() void
        +updateRating(int change) void
        +recordTransfer(double fee) void
        +displayCareerHistory() void
        +displayCareerRecords() void
    }

    class Club {
        -String name
        -String country
        -String league
        -int reputation
        -int financialStrength
        -int trophyPotential
        +Club(String name, String country, String league, int reputation, int financialStrength, int trophyPotential)
        +getName() String
        +getCountry() String
        +getLeague() String
        +getReputation() int
        +getFinancialStrength() int
        +getTrophyPotential() int
        +toString() String
    }

    class ClubDatabase {
        +createClubs() ArrayList~Club~$
    }

    class TransferOffer {
        -Club offeringClub
        -double transferFee
        +TransferOffer(Club offeringClub, double transferFee)
        +getOfferingClub() Club
        +getTransferFee() double
        +displayOffer() void
    }

    class CareerStats {
        -int appearances
        -int goals
        -int assists
        -int cleanSheets
        -int yellowCards
        -int redCards
        -ArrayList~String~ trophies
        +CareerStats()
        +getAppearances() int
        +getGoals() int
        +getAssists() int
        +getCleanSheets() int
        +getYellowCards() int
        +getRedCards() int
        +getTrophies() ArrayList~String~
        +setAppearances(int appearances) void
        +setGoals(int goals) void
        +setAssists(int assists) void
        +setCleanSheets(int cleanSheets) void
        +setYellowCards(int yellowCards) void
        +setRedCards(int redCards) void
        +addTrophy(String trophy) void
        +addStats(CareerStats periodStats) void
        +displayBasicStats() void
        +displayPeriodStats(String position) void
        +displayStats() void
        +displayTrophies() void
    }

    class PositionProfile {
        <<abstract>>
        #Random random
        +generateStats(Player player) CareerStats*
        +evaluatePerformance(CareerStats stats, String position) double*
        #randomRange(int min, int max) int
        #generateAppearances(Player player) int
        #getRatingMultiplier(Player player) double
        #getClubMultiplier(Player player) double
        +updatePlayerRating(Player player, CareerStats stats) void
    }

    class ForwardProfile {
        +generateStats(Player player) CareerStats
        +evaluatePerformance(CareerStats stats, String position) double
    }

    class MidfielderProfile {
        +generateStats(Player player) CareerStats
        +evaluatePerformance(CareerStats stats, String position) double
    }

    class DefenderProfile {
        +generateStats(Player player) CareerStats
        +evaluatePerformance(CareerStats stats, String position) double
    }

    class GoalkeeperProfile {
        +generateStats(Player player) CareerStats
        +evaluatePerformance(CareerStats stats, String position) double
    }

    class TransferEngine {
        -Random random
        -ArrayList~Club~ clubs
        +TransferEngine(ArrayList~Club~ clubs)
        +getContinent(Club club) String
        +generateAcademyOffers(Player player) ArrayList~Club~
        +updateMarketValue(Player player, CareerStats stats) void
        -calculateClubWeight(Player player, Club club) int
        -calculateTransferFee(Player player, Club club) double
        +generateTransferOffers(Player player, CareerStats stats) ArrayList~TransferOffer~
    }

    class TrophyEngine {
        -Random random
        -chance(double probability) boolean
        +getLeagueTrophy(Club club) String
        +getDomesticCup(Club club) String
        +getContinentalTrophy(Club club) String
        +generateClubTrophies(Club club, CareerStats stats) void
        -generateWorldCup(Player player, CareerStats stats) void
        -generateIndividualAwards(Player player, CareerStats stats) void
        +generateTrophies(Player player, CareerStats stats) void
    }

    class ManagerCareer {
        -Club selectedClub
        -CareerStats managerStats
        -Random random
        -ArrayList~Club~ clubs
        -TrophyEngine trophyEngine
        +ManagerCareer(ArrayList~Club~ clubs)
        +getSelectedClub() Club
        +getManagerStats() CareerStats
        +generateOffers(Player player) ArrayList~Club~
        +selectClub(Club club) void
        +simulateSeasons() void
        +start(Player player, Scanner input) void
        +displaySummary() void
    }

    class CareerSimulator {
        -Scanner input
        -ArrayList~Club~ clubs
        -TransferEngine transferEngine
        -TrophyEngine trophyEngine
        -ManagerCareer managerCareer
        -Player player
        +CareerSimulator()
        +main(String[] args) void$
        +start() void
        -getChoice(int min, int max) int
        +createPlayer() void
        +selectAcademy() void
        +progressCareer() void
        +displayPeriodReport(CareerStats periodStats, int previousAge, int previousRating, double previousValue) void
        +handleTransfers(CareerStats periodStats) void
        +displayFinalSummary() void
    }

    %% Inheritance
    PositionProfile <|-- ForwardProfile
    PositionProfile <|-- MidfielderProfile
    PositionProfile <|-- DefenderProfile
    PositionProfile <|-- GoalkeeperProfile

    %% Player relationships
    Player --> Club : current club
    Player "1" o-- "0..*" Club : career history
    Player *-- CareerStats : career statistics
    Player --> PositionProfile : position profile

    %% Club database
    ClubDatabase ..> Club : creates

    %% Transfer relationships
    TransferOffer --> Club : offering club
    TransferEngine o-- Club : available clubs
    TransferEngine ..> TransferOffer : generates
    TransferEngine ..> Player : evaluates
    TransferEngine ..> CareerStats : uses

    %% Trophy relationships
    TrophyEngine ..> Player : evaluates
    TrophyEngine ..> Club : evaluates
    TrophyEngine ..> CareerStats : awards trophies

    %% Position profile relationships
    PositionProfile ..> Player : evaluates
    PositionProfile ..> CareerStats : generates

    %% Manager relationships
    ManagerCareer --> Club : manages
    ManagerCareer o-- Club : available clubs
    ManagerCareer *-- CareerStats : managerial statistics
    ManagerCareer *-- TrophyEngine
    ManagerCareer ..> Player : evaluates

    %% Main simulator relationships
    CareerSimulator *-- Player
    CareerSimulator o-- Club
    CareerSimulator *-- TransferEngine
    CareerSimulator *-- TrophyEngine
    CareerSimulator *-- ManagerCareer
    CareerSimulator ..> ClubDatabase : initializes clubs
    CareerSimulator ..> TransferOffer : processes offers
```
