import sensing::ask;
import looks::say;
import list::*;
import extensions;
import "utils.sc"::*;

on GreenFlag {
    List<str> input = split(ask("input? (replace newline with ;)"));
    str part2input = "";
    for(str i in input) {
        part2input = "${part2input}${i}";
    }
    //compiler bug ^^
    //str part2input = input.joinToString("", (str i) -> i);

    say("Calculating!");

    say("part 1: ${part1(input)}, part 2: ${part2(part2input)}");
}

warp int part2(str input) {
    return calculate(input);
}

warp int part1(List<str> input) {
    int cost = 0;
    for(str barcode in input) {
        cost += calculate(barcode);
    }
    return cost;
}

warp int calculate(str barcode) {
    repeat(barcode.length() + 1) { length ->
        continue if length == 0;

        str outB = produceBarcode(fillBlock(barcode.substring(0, length), barcode), barcode.length());
        return length if(outB.matches(barcode));
    }
    return barcode.length();
}

warp str fillBlock(str block, str barcode) {
    int k = block.length();
    str out = "";
    repeat(k) { r ->
        str c = "?";
        bool found = false;
        repeat(barcode.length()) { i ->
            continue if i % k != r;
            continue if barcode.charAt(i) == '?';
            continue if found;

            c = barcode.charAt(i);
            found = true;
        }
        out = "${out}${c}";
    }
    return out;
}

warp bool str.matches(str expected) {
    return false if this.length() != expected.length();

    repeat(this.length()) { index ->
        //continue if(this.charAt(index) == '?');
        continue if(expected.charAt(index) == '?');

        return false if this.charAt(index) != expected.charAt(index);
    }

    return true;
}

warp str produceBarcode(str input, int desiredLength) {
    int meow = input.length();
    str out = "";
    repeat(desiredLength) { index ->
        out = "${out}${input.charAt(index % meow)}";
    }
    return out;
}