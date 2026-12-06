rainy(vancouver).
rainy(cypress_hills).
cold(cypress_hills).
snowy(X) :- !, rainy(X), cold(X).

% cut still locks C to X, but does NOT bind X to vancouver, so it can find cypress_hills
