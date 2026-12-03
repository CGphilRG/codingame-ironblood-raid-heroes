package com.codingame.game;

import com.codingame.game.core.GameConstants;
import com.codingame.game.core.OverlordAI;
import com.codingame.game.core.RaidEngine;
import com.codingame.game.core.RaidModels.Hero;
import com.codingame.game.core.RaidModels.RaidState;
import com.codingame.game.core.RaidViewer;
import com.codingame.game.core.ScenarioGenerator;
import com.codingame.gameengine.core.AbstractPlayer.TimeoutException;
import com.codingame.gameengine.core.AbstractReferee;
import com.codingame.gameengine.core.GameManager;
import com.codingame.gameengine.core.SoloGameManager;
import com.codingame.gameengine.module.entities.GraphicEntityModule;
import com.codingame.gameengine.module.toggle.ToggleModule;
import com.codingame.gameengine.module.tooltip.TooltipModule;
import com.google.inject.Inject;

import java.util.ArrayList;
import java.util.List;

/**
 * CodinGame Solo Optimization Referee where the player controls the Hero raiding party
 * against the deterministic OverlordAI.
 */
public class Referee extends AbstractReferee {
    @Inject private SoloGameManager<Player> gameManager;
    @Inject private GraphicEntityModule graphicEntityModule;
    @Inject private TooltipModule tooltipModule;
    @Inject private ToggleModule toggleModule;

    private RaidEngine engine;
    private RaidViewer viewer;

    public RaidViewer getViewer() {
        return viewer;
    }

    @Override
    public void init() {
        long[] cfg = ScenarioGenerator.parseSeedAndTier(gameManager.getTestCaseInput());
        RaidState state = ScenarioGenerator.generate(cfg[0], (int) cfg[1]);
        engine = new RaidEngine(state);

        gameManager.setMaxTurns(state.maxRounds);
        gameManager.setFirstTurnMaxTime(1000);
        gameManager.setTurnMaxTime(50);
        gameManager.setFrameDuration(650);

        viewer = new RaidViewer(graphicEntityModule, tooltipModule, toggleModule, engine, GameConstants.ROLE_HEROES);
        viewer.initView("IRONBLOOD CHRONICLES — HEROES");

        Player player = gameManager.getPlayer();
        for (String line : engine.formatInitInputs(GameConstants.ROLE_HEROES)) {
            player.sendInputLine(line);
        }
    }

    @Override
    public void gameTurn(int round) {
        RaidState state = engine.getState();
        state.round = round;

        Player player = gameManager.getPlayer();
        for (String line : engine.formatTurnInputs(GameConstants.ROLE_HEROES)) {
            player.sendInputLine(line);
        }
        player.execute();

        List<String> heroLogs = new ArrayList<>();
        try {
            String cmd = player.getOutputs().get(0).trim();
            engine.executeHeroTurn(cmd, heroLogs);
        } catch (TimeoutException e) {
            viewer.showEndBanner(false, "Hero party timed out!");
            gameManager.putMetadata("Score", 0);
            gameManager.loseGame("Hero party timed out!");
            return;
        } catch (IllegalArgumentException badCmd) {
            viewer.showEndBanner(false, "Invalid Hero command: " + badCmd.getMessage());
            gameManager.putMetadata("Score", 0);
            gameManager.loseGame("Invalid Hero command: " + badCmd.getMessage());
            return;
        }

        for (String log : heroLogs) {
            gameManager.addToGameSummary(GameManager.formatSuccessMessage(log));
        }

        // Check immediate Hero extraction win before Overlord responds
        if (engine.areHeroesVictorious()) {
            int score = engine.computeHeroesScore();
            String msg = "Captive rescued and Boss defeated! Score: " + score;
            viewer.refreshState(false, true);
            viewer.showEndBanner(true, msg);
            gameManager.putMetadata("Score", score);
            gameManager.winGame(msg);
            return;
        }

        viewer.refreshState(true, true);

        // Overlord AI retaliation turn
        List<String> overlordLogs = new ArrayList<>();
        String overlordCmd = OverlordAI.decideCommand(engine);
        engine.executeOverlordTurn(overlordCmd, overlordLogs);
        for (String log : overlordLogs) {
            gameManager.addToGameSummary(GameManager.formatErrorMessage(log));
        }

        viewer.refreshState(false, true);

        if (engine.areAllHeroesDead()) {
            int score = engine.computeHeroesScore();
            String msg = "All Heroes fell under Overlord assault! Score: " + score;
            viewer.showEndBanner(false, "All Heroes fell under Overlord assault!");
            gameManager.putMetadata("Score", score);
            gameManager.loseGame("All Heroes fell under Overlord assault!");
        } else if (round >= state.maxRounds) {
            int score = engine.computeHeroesScore();
            viewer.showEndBanner(false, "Time expired before extraction! Score: " + score);
            gameManager.putMetadata("Score", score);
            gameManager.loseGame("Time expired before Heroes could escape with the Captive!");
        }
    }
}
