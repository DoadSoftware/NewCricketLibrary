package com.cricket.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

import jakarta.persistence.Transient;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
@JsonIgnoreProperties(ignoreUnknown = true)
public class FastestFifty implements Cloneable{

  private int playerId;
  private Team opponentTeam;
  private Ground whichVenue;
  private String matchNumber;
  private int runs;
  private String balls;
  private String status;
  private String playerName;
  
  private int teamId;
  
  @Transient
  private Player player;

public FastestFifty() {
	super();
}

public FastestFifty(int playerId, String balls, Team opponentTeam, Ground whichVenue, String matchNumber, Player player) {
	super();
	this.playerId = playerId;
	this.opponentTeam = opponentTeam;
	this.whichVenue = whichVenue;
	this.matchNumber = matchNumber;
	this.balls = balls;
	this.player = player;
}

public int getTeamId() {
	return teamId;
}

public void setTeamId(int teamId) {
	this.teamId = teamId;
}

public String getPlayerName() {
	return playerName;
}

public void setPlayerName(String playerName) {
	this.playerName = playerName;
}

public int getRuns() {
	return runs;
}

public void setRuns(int runs) {
	if(runs < 0) {
		this.runs = 0;
	}
	else {
		this.runs = runs;
	}
}

public String getBalls() {
	return balls;
}

public void setBalls(String balls) {
	this.balls = balls;
}

public int getPlayerId() {
	return playerId;
}

public void setPlayerId(int playerId) {
	this.playerId = playerId;
}

public Team getOpponentTeam() {
	return opponentTeam;
}

public void setOpponentTeam(Team opponentTeam) {
	this.opponentTeam = opponentTeam;
}

public Player getPlayer() {
	return player;
}

public void setPlayer(Player player) {
	this.player = player;
}

public String getStatus() {
	return status;
}

public void setStatus(String status) {
	this.status = status;
}

public String getMatchNumber() {
	return matchNumber;
}

public void setMatchNumber(String matchNumber) {
	this.matchNumber = matchNumber;
}

public Ground getWhichVenue() {
	return whichVenue;
}

public void setWhichVenue(Ground whichVenue) {
	this.whichVenue = whichVenue;
}

@Override
public String toString() {
	return "FastestFifty [playerId=" + playerId + ", opponentTeam=" + opponentTeam + ", whichVenue=" + whichVenue
			+ ", matchNumber=" + matchNumber + ", runs=" + runs + ", balls=" + balls + ", status=" + status
			+ ", playerName=" + playerName + ", teamId=" + teamId + ", player=" + player + "]";
}

@Override
public FastestFifty clone() throws CloneNotSupportedException {
	FastestFifty clone = null;
    try
    {
        clone = (FastestFifty) super.clone();
    } 
    catch (CloneNotSupportedException e) 
    {
        throw new RuntimeException(e);
    }
    return clone;
}

}