rainy(vancouver) :- !.
rainy(cypress_hills).
cold(cypress_hills).
snowy(X) :- rainy(X), cold(X), !.
snowy(saskatoon).

% Cut on vancouver prevents cypress
% But then the cut on line 4 never happens, which means saskatton can still be found