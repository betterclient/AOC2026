import list::*;
import sensing::ask;
import extensions;
import cast;
import looks::say;

on GreenFlag {
    auto input = split(ask("input? (replace newline with ';')"));
    say("Calculating!");

    List<int> sorted = sortKeysBySeenAmount(input.map((str i) -> cast::toInt(i)));

    say("Part 1: ${
        sorted.take(3).multiply()
    }, Part 2: ${
        sorted.reversed().take(3).multiply()
    }");
}

warp <T> List<T> List<T>.reversed() {
    List<T> out = newList();
    out.reserve(this.length());
    repeat(this.length()) { index ->
        out.add(this[this.length() - 1 - index]);
    }
    return out;
}

warp int List<int>.multiply() {
    int out = this[0];
    for(auto i in this) { index ->
        continue if index == 0;

        out *= i;
    }
    return out;
}

warp List<int> sortKeysBySeenAmount(List<int> keys) {
    List<int> seenKeys = newList();
    List<int> seeAmount = newList();

    keys.forEach((int key) -> {
        int index = seenKeys.indexOf(key);
        if(index == -1) {
            seenKeys.add(key);
            seeAmount.add(1);
        } else {
            seeAmount[index] = seeAmount[index] + 1;
        }
    });

    int i = 1;
    while (i < seeAmount.length()) {
        int ki = seenKeys[i];
        int vi = seeAmount[i];
        int j = i - 1;

        while(j >= 0 && seeAmount[j] < vi) {
            seeAmount[j + 1] = seeAmount[j];
            seenKeys[j + 1] = seenKeys[j];
            j--;
        }

        seeAmount[j + 1] = vi;
        seenKeys[j + 1] = ki;
        i++;
    }

    return seenKeys;
}

warp List<str> split(str input) {
    List<str> out = newList();
    return out if(input.isEmpty());

    int start = 0;
    repeat(input.length()) { i ->
        if(input.charAt(i) === ';') {
            out.add(input.substring(start, i));
            start = i + 1;
        }
    }
    out.add(input.substring(start, input.length()));

    return out;
}