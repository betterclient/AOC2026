import list::*;
import extensions;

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

warp int min(int a, int b) {
    return if (a < b) a else b;
}

warp int max(int a, int b) {
    return if (a > b) a else b;
}

warp <T> List<T> List<T>.reversed() {
    List<T> out = newList();
    out.reserve(this.length());
    repeat(this.length()) { index ->
        out.add(this[this.length() - 1 - index]);
    }
    return out;
}