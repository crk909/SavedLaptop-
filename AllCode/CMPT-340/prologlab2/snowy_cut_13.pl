rainy(vancouver).
rainy(cypress_hills) :- !.
cold(cypress_hills).
snowy(X) :- rainy(X), cold(X), !.
snowy(saskatoon).

% cut happens and stops saskatoon. Cut on line 2 doesnt really do anything
