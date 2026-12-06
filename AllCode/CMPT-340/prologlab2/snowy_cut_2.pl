rainy(vancouver).
rainy(cypress_hills).
cold(cypress_hills).
snowy(X) :- rainy(X), !, cold(X).
snowy(saskatoon).

% Cut locks snowy(C) to snowy(X), which is bound X = vancouver. Therefore cannot even try saskatoon
% C cannot be unified with saskatoon
