# FutSim - Football Career Simulator

## Overview

FutSim is a football career simulator written in Java. The user creates a football player by choosing their continent and position, and plays through an entire career from age 16 to 40. Every turn simulates two seasons of football, generating statistics, trophies, transfer offers, and changes in the player's rating and market value.

After retirement, the player becomes a manager for two seasons before the game displays a final summary of their entire career

I chose this project because of my passion for football and statistics, like in games like FIFA career mode. I wanted to create a simplified version of a career mode that focuses more on statistics, transfers, and career decisions.

## Use Case

The intended users are football fans who want to simulate a football career without actually playing matches.

The user can:
- choose their continent and position
- choose which academy to start at
- simulate seasons and view their statistics
- accept transfer offers or stay at their current club
- win trophies and individual awards
- become a manager after retirement
- view their entire career history and statistics
- start a new career

Every career is different due to the randomization of stats, transfers, trophies, and player development.

## Compilation and Requirements

- Java JDK
- Make

```
make
```

Compiles the program.

```
make run
```

Compiles and runs FutSim.

```
make clean
```

Removes all compiled class files.

```
make test
```

Runs automated simulations used for testing and balancing the game.

## OOP Structure

### Encapsulation

Most attributes in the program are private and are accessed through getters and setters. For example, the Player class stores the player's rating, market value, age, and career statistics.

### Inheritance

PositionProfile is an abstract class that has four child classes:

- ForwardProfile
- MidfielderProfile
- DefenderProfile
- GoalkeeperProfile

Each child class inherits methods from PositionProfile but has its own methods for generating statistics and evaluating performance.

### Polymorphism and Abstraction

The player is assigned a PositionProfile depending on their position. CareerSimulator calls the same generateStats() and evaluatePerformance() methods regardless of the player's position.

Each child class has a different implementation of these methods.

### Data Structures

ArrayLists are used throughout the program to store:
- available clubs
- transfer offers
- career history
- trophies
- managerial offers

A Player object contains a CareerStats object, a PositionProfile object, and a reference to their current Club.

## Classes

- Player: stores information about the player and their career
- Club: stores information about a football club
- ClubDatabase: creates and stores the available clubs
- CareerStats: stores statistics and trophies
- PositionProfile: abstract class for generating stats and updating ratings
- ForwardProfile: generates stats for ST, LW, and RW
- MidfielderProfile: generates stats for CAM, CM, and CDM
- DefenderProfile: generates stats for CB, LB, and RB
- GoalkeeperProfile: generates stats for GK
- TransferOffer: stores the offering club and transfer fee
- TransferEngine: generates academy offers, transfer offers, and market values
- TrophyEngine: generates club trophies and individual awards
- ManagerCareer: handles the managerial career after retirement
- CareerSimulator: main game loop and user interaction

## Algorithm

### CareerSimulator

#### start()

```
initialize club database
initialize transfer engine and trophy engine

set playing to true

while playing:
    display main menu

    if user chooses to start career:
        create player
        select academy
        progress through playing career
        start managerial career
        display final career summary

    else:
        set playing to false
```

#### getChoice()

```
given minimum and maximum choice

while true:
    ask user for input

    if input is an integer:
        if input is within range:
            return input

    print invalid choice
    ask again
```

#### createPlayer()

```
display continents
get continent from user

display positions
get position from user

create new Player with continent and position

depending on position:
    ST, LW, RW:
        assign ForwardProfile

    CAM, CM, CDM:
        assign MidfielderProfile

    CB, LB, RB:
        assign DefenderProfile

    GK:
        assign GoalkeeperProfile
```

#### selectAcademy()

```
generate 2 academy offers using TransferEngine
display offers
get choice from user

set player's current club to selected club
set starting market value to 500000
```

#### progressCareer()

```
while player age is less than 40:
    wait for user to press enter

    store previous age, rating, and market value

    generate statistics for 2 seasons
    update player rating based on performance and age
    generate trophies and individual awards
    add period stats to total career stats

    increase player age by 2
    update market value

    display stats, rating, market value, and trophies

    if player age is less than 40:
        handle transfer offers

when player reaches age 40:
    retire player
```

#### displayPeriodReport()

```
given period stats and previous player information

display age range and current club
display statistics from last 2 seasons

subtract previous rating from current rating
display rating change

subtract previous market value from current market value
display market value change

if trophies were won:
    display trophies

display total career statistics
```

#### handleTransfers()

```
generate transfer offers using TransferEngine

if no offers:
    keep player at current club

else:
    display all offers
    give option to stay at current club
    get choice from user

    if user accepts offer:
        change current club
        add club to career history
        set market value to transfer fee
        record transfer fee

    else:
        stay at current club
```

#### displayFinalSummary()

```
display player information
display total career statistics
display career records
display trophies
display career history
display managerial career summary

return to main menu
```

### Player

#### setCurrentClub()

```
given new club

if club is not null and is different from current club:
    set current club to new club
    add new club to career history
```

#### setMarketValue()

```
set player's market value to given value

if market value is greater than peak market value:
    update peak market value
```

#### updateRating()

```
add rating change to current rating

if rating is greater than 99:
    set rating to 99

if rating is less than 40:
    set rating to 40

if current rating is greater than peak rating:
    update peak rating
```

#### recordTransfer()

```
given transfer fee

add fee to total transfer fees

if fee is greater than highest transfer fee:
    update highest transfer fee
```

#### displayCareerHistory()

```
for each club in career history:
    print club name

    if club is not last club in history:
        print " -> "
```

### CareerStats

#### addStats()

```
given statistics from previous 2 seasons

add appearances to total appearances
add goals to total goals
add assists to total assists
add clean sheets to total clean sheets
add yellow cards to total yellow cards
add red cards to total red cards

add all trophies from period stats to career trophies
```

#### displayPeriodStats()

```
display appearances, goals, and assists

if position is GK, CB, LB, RB, or CDM:
    display clean sheets
```

#### displayTrophies()

```
create ArrayList for trophies already displayed

if trophy list is empty:
    print no trophies

for each trophy in trophy list:
    if trophy has not been displayed:
        set count to 0

        for each trophy in trophy list:
            if trophy names are the same:
                increase count by 1

        print trophy name and count
        add trophy to displayed list
```

### PositionProfile

#### randomRange()

```
given minimum and maximum values

generate random integer between min and max
return random integer
```

#### generateAppearances()

```
generate random number between 1 and 100

if number is 5 or less:
    simulate major injury
    return random appearances between 10 and 34

else if number is 15 or less:
    simulate minor injury
    return random appearances between 35 and 59

else if player age is less than 20:
    return random appearances between 40 and 80

else:
    return random appearances between 60 and 100
```

#### getRatingMultiplier()

```
divide player rating by 75.0
return multiplier
```

A higher rated player will generally generate better statistics.

#### getClubMultiplier()

```
get reputation of current club

calculate teammate bonus using reputation
calculate competition difficulty using reputation

divide teammate bonus by competition difficulty
return multiplier
```

#### updatePlayerRating()

```
evaluate player's performance using period stats

depending on age:
    under 22:
        random change between 1 and 6

    under 26:
        random change between 0 and 5

    under 30:
        random change between -1 and 3

    under 34:
        random change between -3 and 0

    under 38:
        random change between -5 and -2

    otherwise:
        random change between -7 and -4

depending on performance:
    exceptional performance:
        increase rating change by 4

    very good performance:
        increase rating change by 3

    good performance:
        increase rating change by 1

    poor performance:
        decrease rating change by 2

    very poor performance:
        decrease rating change by 4

if player is under 26 and performing well:
    10% chance of additional rating increase
    simulates a breakout season

if rating is 85 or higher:
    reduce positive rating change by 2

if rating is 90 or higher:
    reduce positive rating change by another 2

update player rating
```

This makes younger players more likely to improve and older players more likely to decline. Exceptional players can continue improving but it becomes harder as their rating increases.

### ForwardProfile

#### generateStats()

```
given Player

generate appearances
get rating multiplier and club multiplier

if position is ST:
    generate higher goal rate
    generate lower assist rate

else if position is LW or RW:
    generate lower goal rate
    generate higher assist rate

multiply appearances by goal rate and multipliers
multiply appearances by assist rate and multipliers

generate yellow and red cards

store results in CareerStats
return stats
```

#### evaluatePerformance()

```
calculate goals per game
calculate assists per game

if position is ST:
    give goals more importance than assists

else:
    give goals and assists equal importance

divide result by expected performance for position
return performance score
```

### MidfielderProfile

#### generateStats()

```
given Player

generate appearances
get rating multiplier and club multiplier

depending on position:
    CAM:
        higher goals and assists

    CM:
        moderate goals and assists

    CDM:
        lower goals and assists
        generate clean sheets

multiply rates by appearances and multipliers

generate yellow and red cards
store results in CareerStats
return stats
```

#### evaluatePerformance()

```
calculate goals per game and assists per game

if position is CAM or CM:
    evaluate attacking contributions
    compare to expected performance for position

if position is CDM:
    calculate attacking performance
    calculate defensive performance using clean sheets

    give attacking performance 40% importance
    give defensive performance 60% importance

return performance score
```

### DefenderProfile

#### generateStats()

```
given Player

generate appearances
get rating multiplier and club multiplier

if position is CB:
    low goal and assist rates

else if position is LB or RB:
    low goal rate
    higher assist rate

generate clean sheets
generate yellow and red cards

apply multipliers to goals, assists, and clean sheets

if clean sheets exceed appearances:
    set clean sheets equal to appearances

store results in CareerStats
return stats
```

#### evaluatePerformance()

```
calculate defensive performance using clean sheets
calculate attacking performance using goals and assists

if position is CB:
    defensive performance = 85% importance
    attacking performance = 15% importance

else if position is LB or RB:
    defensive performance = 60% importance
    attacking performance = 40% importance

return combined performance score
```

### GoalkeeperProfile

#### generateStats()

```
given Player

generate appearances

square rating multiplier
multiply by club multiplier

generate clean sheet rate
multiply by appearances and multiplier

if clean sheets exceed appearances:
    set clean sheets equal to appearances

set goals to 0
small chance of getting an assist

generate yellow and red cards

store results in CareerStats
return stats
```

#### evaluatePerformance()

```
calculate clean sheets per appearance

divide clean sheet rate by expected clean sheet rate

return performance score
```

### TransferEngine

#### getContinent()

```
given Club

if country is Brazil or Argentina:
    return South America

if country is USA or Mexico:
    return North America

if country is Saudi Arabia:
    return Asia

otherwise:
    return Europe
```

#### generateAcademyOffers()

```
create ArrayList for weighted club pool

for each club in database:
    weight = 101 - club reputation

    if club is from player's continent:
        multiply weight by 3

    add club to pool as many times as weight

randomly select first club from pool
remove all instances of selected club from pool

randomly select second club from pool

return both clubs
```

Lower reputation clubs are more likely to offer academy positions, but higher reputation clubs are still possible.

#### updateMarketValue()

```
get player rating, age, and performance

calculate base market value:
    500000 * 1.18 raised to (rating - 60)

depending on age:
    multiply value by age modifier

younger players and players in their prime:
    generally have higher value

older players:
    generally have lower value

multiply value by performance modifier

limit market value to between 100000 and 250000000

update player's market value
```

#### calculateClubWeight()

```
given Player and Club

calculate difference between club reputation and player rating

weight = 30 - absolute value of difference

if club reputation is much higher than player rating:
    reduce weight

if player is 34 or older:
    increase weight for clubs outside Europe

    if player previously played for club:
        increase weight

    if club reputation is much higher than rating:
        reduce weight

return weight
```

This makes transfers more realistic by making clubs closer to the player's ability more likely to offer a transfer.

#### calculateTransferFee()

```
given Player and Club

get player's current market value
calculate multiplier based on club financial strength
generate random multiplier between 0.8 and 1.2

multiply market value by both multipliers

limit fee to maximum of 250000000
round fee to nearest 100000
return transfer fee
```

#### generateTransferOffers()

```
create ArrayList for offers

evaluate player's performance

calculate chance of receiving offer
reduce chance for older players

repeat twice:
    if random chance is successful:
        increase number of offers by 1

create weighted pool of clubs

for each club:
    if club is not player's current club:
        calculate club weight
        add club to pool based on weight

for each available offer:
    randomly select club from pool
    calculate transfer fee
    create TransferOffer
    add offer to offers list
    remove selected club from pool

return offers
```

### TrophyEngine

#### chance()

```
given probability

generate random double between 0 and 1

if random double is less than probability:
    return true

else:
    return false
```

#### getLeagueTrophy(), getDomesticCup(), getContinentalTrophy()

```
given Club

use club league or country to determine which
competitions the club participates in

return name of corresponding trophy
```

#### generateClubTrophies()

```
given Club and CareerStats

divide trophy potential by 100
divide reputation by 100

league chance:
    potential cubed * 0.45

domestic cup chance:
    potential squared * 0.25

continental trophy chance:
    potential cubed * reputation squared * 0.15

for each competition:
    if random chance is successful:
        add corresponding trophy to stats
```

Higher reputation clubs with higher trophy potential are more likely to win trophies, but smaller clubs can still win them.

#### generateWorldCup()

```
given Player and CareerStats

set base probability depending on player's continent

calculate rating multiplier:
    (player rating / 90.0) raised to power of 4

multiply probability by rating multiplier

if player is under 20:
    reduce probability

if random chance is successful:
    add FIFA World Cup to trophies
```

#### generateIndividualAwards()

```
evaluate player performance
get club reputation and player rating

Ballon d'Or:
    if performance is exceptional and appearances >= 50:
        calculate probability based on:
            performance
            player rating
            club reputation

        if random chance is successful:
            add Ballon d'Or to trophies

Golden Boot:
    calculate goals per game

    if goals per game >= 0.55 and appearances >= 50:
        calculate probability based on goals per game

        if random chance is successful:
            add league Golden Boot to trophies
```

#### generateTrophies()

```
repeat twice for 2 seasons:
    generate club trophies
    generate individual awards

if player age is divisible by 4:
    generate World Cup opportunity
```

### ManagerCareer

#### generateOffers()

```
create weighted pool of clubs

for each club in database:
    if club is not player's final playing club:
        calculate difference between reputation
        and player's peak rating

        calculate weight based on difference

        if reputation is much higher than peak rating:
            reduce weight

        if player previously played for club:
            increase weight

        add club to pool based on weight

randomly select 2 different clubs from pool

return offers
```

#### start()

```
generate 2 managerial offers

add player's final playing club as third option

display options
get choice from user
set selected club

wait for user to press enter
simulate 2 seasons as manager
display managerial results
```

#### simulateSeasons()

```
repeat twice:
    generate club trophies using TrophyEngine
    store trophies in managerStats
```

Managerial statistics are stored separately from playing career statistics.

## Testing

Individual test classes were used throughout development to test statistics, transfers, player development, and trophy generation.

TestBalancing.java was created to automate the testing process.

### TestBalancing Algorithm

```
for each of the 10 positions:
    repeat 1000 times:
        create player
        assign position profile
        generate academy offers
        automatically select first offer

        while player age is less than 40:
            generate stats
            update rating
            generate trophies
            add stats to career totals
            increase age
            update market value

            generate transfer offers
            automatically accept first offer if available

        record peak rating
        record final rating
        record career statistics
        record trophies
        record peak market value

    calculate averages
    calculate rating distribution
    display results
```

Three rounds of 10000 career simulations were used to balance the game, totaling 30000 simulated careers.

The results were used to adjust rating progression, trophy probabilities, and fix errors in trophy counting.

Manual playthroughs were also used to test the menus, transfer decisions, retirement, managerial career, and final career summary.

## Limitations

- Matches are not individually simulated.
- Statistics are generated in 2 season periods.
- International success is based on continent instead of individual countries.
- Injuries affect appearances but are not individually displayed.
- Club reputation and financial strength are predetermined values.
- Managerial careers only last 2 seasons.
- The game is intended to be a simplified football simulation rather than a completely realistic one.

