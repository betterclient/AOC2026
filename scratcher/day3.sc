import sensing::ask;
import looks::say;
import list::*;
import extensions;

on GreenFlag {
    List<str> input = split(ask("input? (replace newline with ;)"));

    List<List<bool>> grid = input.map((str a) -> {
        List<bool> out = newList();

        repeat(a.length()) { index ->
            out.add(a.charAt(index) == '#');
        }

        return out;
    });

    say("Calculating!");

    say("Part 1: ${part1(grid)}, Part 2: ${part2(grid)}");
}

warp int part1(List<List<bool>> grid) {
    int height = grid.length();
    int out = 0;
    for(List<bool> line in grid) { index ->
        continue if index == height - 1;
        int width = line.length();

        for(bool isOn in line) { rowIndex ->
            continue if rowIndex == width - 1;
            continue if !isOn;

            //check squares going up in size
            repeat(min(height - index, width - rowIndex) - 1) { amnt ->
                //bottom right
                if(grid[index + (amnt + 1)][rowIndex + (amnt + 1)]) {
                    //bottom left
                    if(grid[index + (amnt + 1)][rowIndex]) {
                        //top right
                        if(grid[index][rowIndex + (amnt + 1)]) {
                            out++;
                        }
                    }
                }
            }
        }
    }

    return out;
}

warp int part2(List<List<bool>> grid) {
    int height = grid.length();
    int out = 0;
    for(List<bool> line in grid) { index ->
        continue if index == height - 1;
        int width = line.length();

        for(bool isOn in line) { rowIndex ->
            continue if rowIndex == width - 1;
            continue if !isOn;

            //check squares going up in size
            repeat(min(height - index, width - rowIndex) - 1) { amnt ->
                repeat(max(0, min(rowIndex + 1, height - index - amnt - 1))) { rotation ->

                    //bottom right
                    if(grid[index + (amnt + 1) + rotation][rowIndex + (amnt + 1) - rotation]) {
                        //bottom left
                        if(grid[index + (amnt + 1)][rowIndex - rotation]) {
                            //top right
                            if(grid[index + rotation][rowIndex + (amnt + 1)]) {
                                out++;
                            }
                        }
                    }

                }
            }
        }
    }

    return out;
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

warp int min(int a, int b) {
    return if (a < b) a else b;
}

warp int max(int a, int b) {
    return if (a > b) a else b;
}