rainy(vancouver).
rainy(cypress_hills).
cold(cypress_hills) :- !.
snowy(X) :- rainy(X), cold(X).
snowy(saskatoon).

% Same here, cut only stops more cold(), there are no more, so finds both