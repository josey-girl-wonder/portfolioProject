// Browser adaptation of Josey's MadLibs.java.
(() => {
    const game = document.querySelector("#madLibsGame");
    if (!game) return;

    const board = game.querySelector(".gameTranscript");
    const output = game.querySelector("[data-log]");
    const prompt = game.querySelector("[data-prompt]");
    const form = game.querySelector("form");
    const input = game.querySelector("input");
    const start = game.querySelector("[data-start]");
    const error = game.querySelector("[data-error]");

    const welcome = "Welcome to Jojo's Mad Libs game!\nTogether, we will create a silly story.\nUse your imagination and fill in the blanks with the appropriate words.";
    const prompts = [
    "What is your first name?",
    "Please enter a celebrity's name:",
    "Please enter an adjective:",
    "Please enter the name of a city:",
    "Please enter an occupation that does not start with a vowel:",
    "Please enter a hobby ending in -ing:",
    "Please enter a whole number greater than 2 (use digits):",
    "Please enter an emotion or feeling:",
    "Please enter a silly object:",
    "Please enter an adverb:",
    "Please enter an emotion:",
    "Please enter a plural body part:",
    "Please enter a different plural body part:",
    "Please enter an adjective:",
    "Please enter a past tense verb:",
    "Please enter a different past tense verb:",
    "Please enter a sound:"
];
    // Numbers point to the original answers, in prompt order.
    const story = [
        ["\n",0," and Jojo's Silly Story"],
        ["Once upon a time, there was a beautiful princess named ",1,"."],
        ["She lived in a very ",2," castle, in a kingdom called ",3,"shire."],
        ["One day, Princess ",1," woke up and decided it was finally time for her to achieve her dream of becoming a ",4,"."],
        ["First, she would need to practice ",5,", since every great ",4," started there."],
        ["She knew in her heart this journey would take ",6," hours, but it would be worth it if it would make her feel ",7,"."],
        ["She grabbed her lucky ",8,", and ran ",9," out of the castle."],
        ["She went straight to the local ",5," master. Luckily, he was feeling ",10," that day, so he agreed to help!"],
        ["For the next few weeks, the princess dutifully worked under him for the required ",6," hours."],
        ["Every day, she arrived home with sore ",11," and ",12,", but she never gave up."],
        ["Finally, that fateful day came. She would prove that she was a ",5," master."],
        ["She was required to compete in the ",13," tournament."],
        ["She stepped out onto the field, remembering her training. She ",14," and ",15," her way to victory!"],
        ["The crowd let out a loud \"",16,"\" as she was crowned the ",5," champion."],
        ["And Princess ",1,", now known as Princess ",1," the ",5," master, lived happily ever after."]
    ];

    let answers = [];

    function showPrompt() {
        prompt.textContent = prompts[answers.length];
        input.setAttribute("aria-label", prompts[answers.length]);
        input.inputMode = answers.length === 6 ? "numeric" : "text";
        board.scrollTop = board.scrollHeight;
    }

    start.addEventListener("click", () => {
        answers = [];
        output.textContent = welcome;
        error.textContent = "";
        error.hidden = true;
        input.value = "";
        start.hidden = true;
        form.hidden = false;
        showPrompt();
        input.focus();
    });

    form.addEventListener("submit", event => {
        event.preventDefault();
        if (form.hidden) return;
        const value = input.value.trim();
        const isNumber = answers.length === 6;
        if (!value || (isNumber && (!/^\d+$/.test(value) || Number(value) <= 2 || Number(value) > 2147483647))) {
            error.textContent = isNumber ? "Enter a whole number from 3 to 2,147,483,647." : "Type an answer to continue.";
            error.hidden = false;
            input.focus();
            return;
        }
        error.textContent = "";
        error.hidden = true;
        answers.push(isNumber ? String(Number(value)) : value);
        input.value = "";
        if (answers.length < prompts.length) {
            // The current prompt is inside the game window, not below the input.
            showPrompt();
            input.focus();
            return;
        }

        prompt.textContent = "";
        output.textContent = story.map(line => line.map(part =>
            typeof part === "number" ? answers[part] : part
        ).join("")).join("\n").trimStart();
        form.hidden = true;
        start.textContent = "Play Again";
        start.hidden = false;
        board.focus({ preventScroll: true });
        board.scrollTop = 0;
    });

    start.disabled = false;
})();
