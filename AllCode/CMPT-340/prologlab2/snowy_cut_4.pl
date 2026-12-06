rainy(vancouver).
rainy(cypress_hills).
cold(cypress_hills).
snowy(X) :- !, rainy(X), cold(X).
snowy(saskatoon).

% C is bound to X by the cut, so saskatoon is not found
