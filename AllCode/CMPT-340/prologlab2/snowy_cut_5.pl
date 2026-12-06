rainy(vancouver).
rainy(cypress_hills).
cold(cypress_hills).
snowy(saskatoon).
snowy(X) :- !, rainy(X), cold(X).
snowy(regina).

% Does not prevent from finding the previous snowy matches, the cut just prevents C from unifying later, so saskatoon and cypress_hills
% But no regina
