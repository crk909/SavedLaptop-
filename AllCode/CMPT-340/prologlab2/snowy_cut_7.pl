rainy(vancouver).
rainy(cypress_hills) :- !.
cold(cypress_hills).
snowy(X) :- rainy(X), cold(X).
snowy(saskatoon).

% This cut only stops future rainy() from being found, so here essentially nothing happens