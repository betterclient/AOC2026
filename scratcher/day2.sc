import sensing::ask;
import looks::say;
import extensions;
import list::*;

on GreenFlag {
    str input = ask("input?");
    say("Calculating!");

    say("Part 1: ${part1(input)}, Part 2: ${part1(sort(input))}");
}

warp str sort(str input) {
    List<char> seenKeys = newList();
    List<int> seeAmount = newList();
    repeat(input.length()) { index ->
        char travelTo = input.charAt(index);

        int i = seenKeys.indexOf(travelTo);
        if(i != -1) {
            seeAmount[i] = seeAmount[i] + 1;
        } else {
            seenKeys.add(travelTo);
            seeAmount.add(1);
        }
    }

    str out = "";

    (char) -> void add = (char letter) -> {
        int i = seenKeys.indexOf(letter);
        return if(i == -1);

        repeat(seeAmount[i]) {
            out = "${out}${letter}";
        }
    };

    //roygbv
    add('r');
    add('v');
    add('b');
    add('g');
    add('y');
    add('o');

    return out;
}

warp int part1(str input) {
    str waypoints = "roygbvroygbv";
    int distance = 0;
    int position = 0;

    repeat(input.length()) { index ->
        char travelTo = input.charAt(index);

        //find the next input in waypoints after position
        int nextIndex = 0;
        repeat(waypoints.length()) { wpIndex ->
            continue if(wpIndex <= position);

            if(waypoints.charAt(wpIndex) == travelTo) {
                nextIndex = wpIndex;
                break;
            }
        }

        //travel there
        distance += nextIndex - position;
        position = if(nextIndex >= 6) nextIndex - 6 else nextIndex;
    }

    return distance;
}