import random
import time

lst = []
res_user = []
machine_give = []

loop = True
i = 0
intentos = 0

print("Hola campeón. Vamos a jugar.")
print("Déjame que piense ... hummm ...")
time.sleep(1)
print("Ya he elegido la lista de números!")

while i < 5:
    lst = lst + [random.randint(1, 10)]
    machine_give.append(0)
    i += 1

while loop:

    counter = 0
    intentos += 1
    res_user.clear()

    print("Adivínala:")

    while len(res_user) < 5:
        res = input()
        if res.lower() == "respuestas":
            intentos -= 1
            res_user.clear()
            print("Mi respuesta es:", machine_give, " La solución es:", lst)
            print("Adivínala:")
        elif not res.isdigit():
            intentos -= 1
            res_user.clear()
            print("No se puede/n escribir palabras")
            print("Adivínala:")
        else:
            res_user.append(res)

    res_user = list(map(int, res_user))

    for j in range(5):
        if lst[j] == res_user[j]:
            machine_give[j] = 1
            counter += 1
        else:
            machine_give[j] = 0

    if counter == 5:
        print(f"Muy bien!! Ganaste!! Has usado {intentos} intentos")
        loop = False
        break
    else:
        print("Mi respuesta:", machine_give)
