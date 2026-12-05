# futSim-final

``` mermaid


classDiagram
    class Player {
        -int age
        -String continent
        -String position
        -double marketValue
        -Club currentClub
        -CareerStats stats
        -PositionProfile profile
        -ArrayList~Club~ careerHistory
        +Player(String continent, String position)
        +increaseAge() void
        +setCurrentClub(Club club) void
        +addToHistory(Club club) void
        +getStats() CareerStats
    }

    class Club {
        -String name
        -int reputation
        -int financialStrength
        -int trophyPotential
        +getName() String
        +getReputation() int
    }

    class TransferOffer {
        -Club offeringClub
        -double transferFee
        +TransferOffer(Club club, double fee)
        +getOfferingClub() Club
        +getTransferFee() double
    }

    class CareerStats {
        -int appearances
        -int goals
        -int assists
        -int cleanSheets
        -int yellowCards
        -int redCards
        -int leagueTitles
        -int championsLeagues
        -int worldCups
        -int ballonDors
        +addStats(CareerStats periodStats) void
        +displayStats() void
    }

    class PositionProfile {
        <<abstract>>
        +generateStats(String position, Club club) CareerStats
    }

    class ForwardProfile {
        +generateStats(String position, Club club) CareerStats
    }

    class MidfielderProfile {
        +generateStats(String position, Club club) CareerStats
    }

    class DefenderProfile {
        +generateStats(String position, Club club) CareerStats
    }

    class GoalkeeperProfile {
        +generateStats(String position, Club club) CareerStats
    }

    class ManagerCareer {
        -Club selectedClub
        +generateOffers() ArrayList~Club~
        +selectClub(Club club) void
        +simulateSeasons() void
    }

    class CareerSimulator {
        -Player player
        -ArrayList~Club~ clubs
        -ArrayList~TransferOffer~ offers
        +start() void
        +createPlayer() void
        +selectAcademy() void
        +generateOffers() void
        +progressCareer() void
        +displayPeriodStats() void
        +retirePlayer() void
        +displayFinalSummary() void
    }

    Player --> Club : plays for
    Player *-- CareerStats
    Player --> PositionProfile
    Player --> Club : career history
    PositionProfile <|-- ForwardProfile
    PositionProfile <|-- MidfielderProfile
    PositionProfile <|-- DefenderProfile
    PositionProfile <|-- GoalkeeperProfile
    TransferOffer --> Club
    CareerSimulator *-- Player
    CareerSimulator o-- Club
    CareerSimulator o-- TransferOffer
    CareerSimulator --> ManagerCareer


```
