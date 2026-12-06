ever_married_to(diana, charles).
ever_married_to(camilla, charles).
ever_married_to(charles, diana).
ever_married_to(charles, camilla).
ever_married_to(william, catherine).
ever_married_to(catherine, william).
ever_married_to(harry, meghan).
ever_married_to(meghan, harry).
child_of(william, diana).
child_of(william, charles).
child_of(harry, diana).
child_of(harry, charles).
child_of(george, william).
child_of(george, catherine).
child_of(charlotte, william).
child_of(charlotte, catherine).
child_of(louis, william).
child_of(louis, catherine).
child_of(archie, harry).
child_of(archie, meghan).
child_of(lilibet, harry).
child_of(lilibet, meghan).
male(charles).
male(william).
male(harry).
male(george).
male(louis).
male(archie).
female(diana).
female(camilla).
female(catherine).
female(meghan).
female(charlotte).
female(lilibet).
deceased(diana).
senior_royal(diana).
senior_royal(charles).
senior_royal(camilla).
senior_royal(william).
senior_royal(catherine).
senior_royal(george).
senior_royal(charlotte).
senior_royal(louis).

% End of part 1

% Want U to be uncle of Y. U must be male, Y will be parent of X, then have to check if U and Y are siblings by finding shared parents A and B 
% A and B cannot be same person, but since the parents could be flipped to find second, lock one to being male parent
uncle_of(U,X) :- male(U), child_of(X,Y), child_of(U,A), child_of(Y,A), child_of(U,B), child_of(Y,B), male(A), not(A==B), not(U==Y).

% For G to be grandmother of C, G must be female, and someone who is child of G must be parent of camilla
% I have interpreted this as NOT including step-grandmothers, such as camilla
grandmother_of(G,C) :- female(G), child_of(P,G), child_of(C,P).

% For C to be Grandson of G, must have parent who is child of G, and C must be male
grandson_of(C,G) :- male(C), child_of(C, P), child_of(P,G).

% These are more straightforward, I dont think I need to comment them
parent_of(P, C) :- child_of(C, P).

mother_of(M, C) :- female(M), child_of(C, M).

stepmother_of(M, C) :- female(M), not(child_of(C, M)), ever_married_to(M, H), child_of(C, H).

son_of(C, P) :- male(C), child_of(C, P).


% End of Part 2
