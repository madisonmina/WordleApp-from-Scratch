import collections
import random
import os
import sys
import argparse

# Load word list
def load_word_list(word_list_str=None):
    # script_dir = os.path.dirname(os.path.abspath(__file__))
    # file_path = os.path.join(script_dir, '..', 'resources', 'wordle-official-1.txt')
    # with open(file_path, 'r') as f:
    #     wordlist = [line.strip().lower() for line in f if len(line.strip()) == 5]
    #     print(wordlist)
    #     return wordlist
    wordlist = word_list_str.split(',')
    wordlist = [word.lower() for word in wordlist]
    print(wordlist)
    return wordlist

# Calculate letter frequencies
def get_letter_frequencies(words):
    freq = collections.Counter()
    for word in words:
        freq.update(word)
    return freq

# Score a word based on letter frequencies
def score_word(word, frequencies):
    # Count each letter only once
    return sum(frequencies[c] for c in set(word))

def process_feedback(guess, feedback):
    """Process the Wordle feedback for a guess.
    feedback should be a string of length 5 where:
    'g' = green (correct letter, correct position)
    'y' = yellow (correct letter, wrong position)
    'x' = gray (letter not in word)
    """
    must_contain = set()  # Letters that must be in the word
    position_chars = [set('abcdefghijklmnopqrstuvwxyz') for _ in range(5)]  # Possible letters at each position
    excluded_chars = set()  # Letters that are not in the word
    char_min_count = {}  # Minimum number of times a letter must appear

    # First pass: Process greens and collect letters
    for i, (letter, result) in enumerate(zip(guess, feedback)):
        if result == 'g':
            # Green: letter must be at this position
            position_chars[i] = {letter}
            must_contain.add(letter)
        elif result == 'y':
            # Yellow: letter must be in word but not at this position
            position_chars[i].discard(letter)
            must_contain.add(letter)
        else:  # result == 'x'
            # If the letter appears elsewhere as green/yellow, only remove it from this position
            if letter not in must_contain:
                excluded_chars.add(letter)
                # Remove from all positions if it's not a must_contain letter
                for pos_set in position_chars:
                    pos_set.discard(letter)
            else:
                # Just remove from this position
                position_chars[i].discard(letter)

    # Count minimum occurrences of each letter based on greens and yellows
    for letter in must_contain:
        count = sum(1 for l, f in zip(guess, feedback) if l == letter and (f == 'g' or f == 'y'))
        char_min_count[letter] = max(char_min_count.get(letter, 0), count)

    return position_chars, must_contain, excluded_chars, char_min_count

def filter_candidates(candidates, guess, feedback):
    """Filter candidate words based on the feedback from a guess."""
    position_chars, must_contain, excluded_chars, char_min_count = process_feedback(guess, feedback)

    filtered = []
    for word in candidates:
        valid = True
        # Check each position matches allowed characters
        for i, letter in enumerate(word):
            if letter not in position_chars[i]:
                valid = False
                break

        if not valid:
            continue

        # Check must_contain letters are present
        for letter in must_contain:
            if letter not in word:
                valid = False
                break

        if not valid:
            continue

        # Check excluded letters
        for letter in excluded_chars:
            if letter in word and letter not in must_contain:
                valid = False
                break

        if not valid:
            continue

        # Check minimum letter counts
        for letter, min_count in char_min_count.items():
            if word.count(letter) < min_count:
                valid = False
                break

        if valid:
            filtered.append(word)

    return filtered

def solve_wordle(word_list, target_word=None, feedbacks=None, max_attempts=6, interactive=False):
    """
    Solve a Wordle puzzle with different modes:
    1. If target_word is provided, it will play against that word automatically
    2. If feedbacks is provided, it will use those pre-defined feedbacks
    3. If interactive is True, it will ask for feedback from user

    Returns a tuple of (success, num_attempts, guesses)
    """
    frequencies = get_letter_frequencies(word_list)
    candidates = word_list.copy()
    guesses = []

    for attempt in range(max_attempts):
        # Sort remaining candidates by score and pick the highest scoring one
        candidates.sort(key=lambda w: score_word(w, frequencies), reverse=True)
        guess = candidates[0]
        guesses.append(guess)

        # Different ways to get feedback
        if target_word:
            # Auto-generate feedback if target word is provided
            feedback = ''
            for i, letter in enumerate(guess):
                if letter == target_word[i]:
                    feedback += 'g'
                elif letter in target_word:
                    feedback += 'y'
                else:
                    feedback += 'x'
            print(f"Guess {attempt + 1}: {guess} -> {feedback}")
        elif feedbacks and attempt < len(feedbacks):
            # Use pre-defined feedback
            feedback = feedbacks[attempt]
            print(f"Guess {attempt + 1}: {guess} -> {feedback}")
        elif interactive:
            # Get feedback from user
            print(f"\nGuess {attempt + 1}: {guess}", flush=True)
            feedback = input("Enter feedback (g=green, y=yellow, x=gray): ").lower()
            while len(feedback) != 5 or any(c not in 'gyx' for c in feedback):
                print("Invalid feedback! Use 'g' for green, 'y' for yellow, 'x' for gray", flush=True)
                feedback = input("Enter feedback: ").lower()
        else:
            print("Error: No method provided to get feedback")
            return False, attempt, guesses

        if feedback == 'ggggg':
            return True, attempt + 1, guesses

        # Filter candidates based on feedback
        candidates = filter_candidates(candidates, guess, feedback)
        if not candidates:
            print("No valid candidates remaining! Something went wrong.", flush=True)
            return False, attempt + 1, guesses

    return False, max_attempts, guesses

def main():
    parser = argparse.ArgumentParser(description='Wordle Solver')
    parser.add_argument('--target', type=str, help='Target word to solve for')
    parser.add_argument('--feedbacks', type=str, nargs='+', help='Pre-defined feedbacks to use')
    parser.add_argument('--interactive', action='store_true', help='Interactive mode')
    parser.add_argument('--wordlist', type=str, help='Path to a word list file')
    args = parser.parse_args()


    words = load_word_list(args.wordlist)

    if args.target:
        # Auto mode with target word
        print(f"Solving Wordle for target word: {args.target}")
        success, attempts, guesses = solve_wordle(words, target_word=args.target)
    elif args.feedbacks:
        # Using pre-defined feedbacks
        print(f"Solving Wordle with pre-defined feedbacks")
        success, attempts, guesses = solve_wordle(words, feedbacks=args.feedbacks)
    else:
        # Interactive mode
        print("Welcome to Wordle Solver!", flush=True)
        print("Enter feedback for each guess using:", flush=True)
        print("  g = green (correct letter, correct position)", flush=True)
        print("  y = yellow (correct letter, wrong position)", flush=True)
        print("  x = gray (letter not in word)", flush=True)
        success, attempts, guesses = solve_wordle(words, interactive=True)

    if success:
        print(f"\nSolved in {attempts} attempts!", flush=True)
    else:
        print(f"\nFailed to solve in {attempts} attempts.", flush=True)
    print("Guesses:", " -> ".join(guesses), flush=True)

    # Return the guesses as a structured response
    result = {
        "success": success,
        "attempts": attempts,
        "guesses": guesses
    }
    print(f"RESULT: {result}")

if __name__ == "__main__":
    main()