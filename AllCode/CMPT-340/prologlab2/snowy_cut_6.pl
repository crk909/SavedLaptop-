rainy(vancouver):- !.
rainy(cypress_hills).
cold(cypress_hills).
snowy(X) :- rainy(X), cold(X).
snowy(saskatoon).

% rainy(C) binds C to vancouver, so only vancouver can match

% snowy(C) gets to rainy(vancouver), and the cut locks X to vancouver, stopping the checking of cypress_hills
% But this does NOT lock C to saskatoon, so it can still match saskatoon
% C = saskatoon
