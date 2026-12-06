# rainy(vancouver).
rainy(cypress_hills).
cold(cypress_hills).
snowy(X) :- rainy(X), !, cold(X).

% Now it cannot find cypress since the cut prevents X from being bound to anything other than Vancouver. It is "locked"
% Therefore the goal fails, returning false

% IF rainy(vancouver) removed, then it will be able to find cypress hills