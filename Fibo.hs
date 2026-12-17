module Ejercicios where
{-
resto:: Int -> Int -> Int
resto a b
    | a < b = a
    | otherwise = resto(a-b)b

sumatorio :: Int -> Int -> Int
sumatorio a b 
    | a < b = a + sumatorio (a + 1) b
    | a > b = 0
    | a == b = a

reverso::[a] -> [a]
reverso [] =  []
reverso (x:xs) = reverso xs ++ [x]


divisible:: Int -> Int -> Bool
divisible a b 
    | b == 0 = False
    | mod a b == 0 = True
    | otherwise = False 
-}

divisores:: Int -> [Int]
divisores n = divisoresDesde n 2

divisoresDesde:: Int -> Int -> [Int]
disivoresDesde n d 
    |
    |
    |
