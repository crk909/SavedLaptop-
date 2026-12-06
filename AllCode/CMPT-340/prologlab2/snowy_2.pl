% Backtracking Exmaple
rainy(vancouver).
rainy(cypress_hills).
cold(cypress_hills).
snowy(X) :- rainy(X), cold(X).
snowy(saskatoon).


% Backtracking shows it will match cypress_hills, but then also find saskatoon after semicolon

