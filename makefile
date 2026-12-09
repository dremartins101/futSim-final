
all: CareerSimulator.class

CareerSimulator.class: CareerSimulator.java ManagerCareer.class TransferEngine.class TrophyEngine.class ClubDatabase.class Player.class ForwardProfile.class MidfielderProfile.class DefenderProfile.class GoalkeeperProfile.class
	javac -g CareerSimulator.java

ManagerCareer.class: ManagerCareer.java Player.class TrophyEngine.class Club.class
	javac -g ManagerCareer.java

TransferEngine.class: TransferEngine.java Player.class TransferOffer.class Club.class
	javac -g TransferEngine.java

TrophyEngine.class: TrophyEngine.java Player.class CareerStats.class Club.class
	javac -g TrophyEngine.java

TransferOffer.class: TransferOffer.java Club.class
	javac -g TransferOffer.java

ForwardProfile.class: ForwardProfile.java PositionProfile.class
	javac -g ForwardProfile.java

MidfielderProfile.class: MidfielderProfile.java PositionProfile.class
	javac -g MidfielderProfile.java

DefenderProfile.class: DefenderProfile.java PositionProfile.class
	javac -g DefenderProfile.java

GoalkeeperProfile.class: GoalkeeperProfile.java PositionProfile.class
	javac -g GoalkeeperProfile.java

PositionProfile.class: PositionProfile.java Player.java CareerStats.class Club.class
	javac -g PositionProfile.java

Player.class: Player.java PositionProfile.class CareerStats.class Club.class
	javac -g Player.java

CareerStats.class: CareerStats.java
	javac -g CareerStats.java

ClubDatabase.class: ClubDatabase.java Club.class
	javac -g ClubDatabase.java

Club.class: Club.java
	javac -g Club.java

run: all
	java CareerSimulator
test: all TestBalancing.java
	javac -g TestBalancing.java
	java TestBalancing

clean:
	rm -f *.class

