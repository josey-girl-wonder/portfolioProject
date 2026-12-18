// Browser adaptation. Dialogue and order match the original Java console game.
(() => {
    const words = ["FUNK", "BURP", "POOF", "QUACK", "SNAIL", "PANTS", "GNOME", "SMUSH", "PUTTY", "FLAPJACKS"];
    const intro = [
        "Hi! Welcome to the Crazy Difficult Guessing Game 3000.",
        "I'll think of a super secret word, and you will have to guess that word, one letter at a time.",
        "But beware! You only have 7 guesses to figure out the word before it's GAME OVER!!!",
        "So, the stakes are pretty high. Good luck!",
        "",
        "After all of that, are you sure you still want to play?"
    ];
    const tease = [
        "Just kidding, it doesn't matter what you said, because I'M the boss here and EVERYONE has to play! >:)",
        "Press enter to start!"
    ];
    const rules = [
        "Alright buddy, it's guessing time.",
        "Now it may help you to remember you can only guess one letter at a time.",
        "If you guess more than one letter at a time, I am going to assume you just meant to guess the first letter.",
        "Also, if you guess the same letter multiple times, you still lose a guess.",
        "Why? Because it's my game, my rules!"
    ];

    function newRound(word = words[Math.floor(Math.random() * words.length)]) {
        return { word, revealed: Array(word.length).fill("_"), turns: 7, guesses: [], result: "", message: "" };
    }

    function makeGuess(round, input) {
        if (round.result || !input.trim()) return round;
        const letter = input.trim().toUpperCase().charAt(0);
        const repeated = round.guesses.includes(letter);
        const revealed = round.revealed.map((slot, i) => round.word[i] === letter ? letter : slot);
        const turns = round.turns - 1;
        const guesses = [...round.guesses, letter];
        const won = !revealed.includes("_");
        const result = won ? "won" : turns === 0 ? "lost" : "";
        const message = repeated ? "You guessed that already!" : round.word.includes(letter) ? "Correct!" : "Incorrect!";
        return { word: round.word, revealed, turns, guesses, result, message };
    }

    function ending(round) {
        const secret = "My super secret word was " + round.word;
        if (round.word === "FLAPJACKS") {
            return ["GAME OVER!!!", secret, "Which...now that I think about it...is impossible to guess in 7 guesses.", "To be fair, I did say this was a crazy difficult game.", "Thanks for playing!"];
        }
        if (round.result === "lost") {
            return ["GAME OVER!!!", "Don't feel too bad, this is, after all, a crazy difficult game.", secret, "Thanks for playing!"];
        }
        return ["WOAH! YOU'RE A WINNER!", "Honestly, I didn't expect that. But props to you for guessing my super secret word.", "I guess I should've thought of something harder than " + round.word, "Thanks for playing!"];
    }

    if (typeof module !== "undefined" && module.exports) module.exports = { newRound, makeGuess, ending, intro, tease, rules };
    if (typeof document === "undefined") return;
    const game = document.getElementById("guessingGame");
    if (!game) return;
    const log = game.querySelector("[data-log]");
    const windowBox = game.querySelector("[data-window]");
    const form = game.querySelector("form");
    const input = game.querySelector("input");
    const start = game.querySelector("[data-start]");
    let stage = "intro";
    let round;

    function write(lines, reset = false) {
        if (reset) log.textContent = "";
        log.append(document.createTextNode((log.textContent ? "\n" : "") + lines.join("\n")));
        windowBox.scrollTop = windowBox.scrollHeight;
    }

    function showPrompt() {
        write(["", round.revealed.join(" "), "", "Guess a letter:"]);
    }

    const choices = game.querySelector("[data-choices]");
    const choiceButtons = ["[data-yes]", "[data-no]", "[data-scared]"].map((selector) => game.querySelector(selector));
    function answerQuestion() {
        if (stage !== "intro") return;
        write(["", ...tease]);
        stage = "tease";
        choices.hidden = true;
        start.hidden = false;
        start.textContent = "Continue";
        start.focus();
    }
    choiceButtons.forEach((button) => {
        button.addEventListener("click", answerQuestion);
        button.disabled = false;
    });

    start.addEventListener("click", () => {
        if (stage === "finished") {
            stage = "intro";
            write(intro, true);
            windowBox.scrollTop = 0;
            start.hidden = true;
            choices.hidden = false;
            choiceButtons[0].focus();
        } else if (stage === "tease") {
            stage = "playing";
            round = newRound();
            write(["", ...rules]);
            showPrompt();
            start.hidden = true;
            form.hidden = false;
            input.value = "";
            input.focus();
        }
    });

    form.addEventListener("submit", (event) => {
        event.preventDefault();
        if (stage !== "playing") return;
        const next = makeGuess(round, input.value);
        if (next === round) return;
        const letter = next.guesses[next.guesses.length - 1];
        round = next;
        write(["> " + letter, "", round.message, "Guesses Remaining: " + round.turns, "Guessed Letters: " + round.guesses.join(" ")]);
        input.value = "";
        if (round.result) {
            write(["", ...ending(round)]);
            stage = "finished";
            form.hidden = true;
            start.hidden = false;
            start.textContent = "Play Again";
            start.focus();
        } else {
            showPrompt();
            input.focus();
        }
    });

    write(intro, true);
    windowBox.scrollTop = 0;
    start.disabled = false;
})();