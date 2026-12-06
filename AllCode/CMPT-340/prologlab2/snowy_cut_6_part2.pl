rainy(cypress_hills).
rainy(vancouver):- !.
rainy(regina).
cold(cypress_hills).
cold(regina).
snowy(X) :- rainy(X), cold(X).
snowy(saskatoon).

% rainy(C) now finds cypress hills, and then vancouver, but ignores regina because of the cut
% then the rainy within snowy(C) matches the same 2. So cypress hills is found, but regina is not

