rainy(vancouver).
rainy(cypress_hills).
cold(cypress_hills).
snowy(X) :- rainy(X), cold(X), !.

% rainy vancouver -> cold vancouver is false, so backtracks
% cypress hills is true, true, but then the cut will stop future snowy matches.

