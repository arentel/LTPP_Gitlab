# Juego hundir la flota
import random

lst_b = [4, 3, 3, 2, 2, 2, 1, 1, 1, 1]
lst_l = ['A','B','C','D','E','F','G','H','I','J']
dic_l = { 'A':0, 'B':1, 'C':2, 'D':3, 'E':4,
'F':5, 'G':6, 'H':7, 'I':8, 'J':9 }

TOTAL_CASILLAS = sum(lst_b) 

def crear_tablero():
    tablero = []
    for i in range(10):
        tablero.append(['-'] * 10)
    return tablero

def imprimir_tablero(tablero):
    print("    ", " ".join(lst_l))
    for j in range(10):
        if j != 9:
            print("", j + 1, ": " + " ".join(tablero[j]))
        else:
            print(j + 1, ": " + " ".join(tablero[j]))

def dentro(fila, col):
    return 0 <= fila <= 9 and 0 <= col <= 9


def coord_a_pos(texto):
    texto = texto.strip().upper()
    if len(texto) < 2:
        return None
    letra = texto[0]
    numero = texto[1:]
    if letra not in dic_l or not numero.isdigit():
        return None
    fila = int(numero) - 1
    if fila < 0 or fila > 9:
        return None
    return (fila, dic_l[letra])

def pos_a_coord(fila, col):
    return lst_l[col] + str(fila + 1)


# ---------------------------------------------------------------- colocar barcos

def se_puede_colocar(tablero, i, j, ori, n):

    for k in range(n):
        if ori == 1:
            fila = i + k
            col = j
        else:
            fila = i
            col = j + k

        for df in range(-1, 2):
            for dc in range(-1, 2):
                f = fila + df
                c = col + dc
                if f < 0 or f > 9 or c < 0 or c > 9:
                    continue
                if tablero[f][c] == 'O':
                    return False
    return True


def colocar_barcos(tablero, n):

    while True:

        ori = random.randint(0, 1)

        if ori == 1:
            i = random.randint(0, 10 - n)  # fila
            j = random.randint(0, 9)  # columna
        else:
            i = random.randint(0, 9)  # fila
            j = random.randint(0, 10 - n)  # columna

        if se_puede_colocar(tablero, i, j , ori, n):
            if ori == 1:
                for k in range(n):
                    tablero[i + k][j] = 'O'
            else:
                for k in range(n):
                    tablero[i][j + k] = 'O'
            break

def poner_barcos(tablero):
    for i in lst_b:
        colocar_barcos(tablero, i)

def barco_hundido(tablero, fila, col):
    for df, dc in [(-1, 0), (1, 0), (0, -1), (0, 1)]:
        f = fila + df
        c = col + dc
        while dentro(f, c) and tablero[f][c] in ('O', 'X'):
            if tablero[f][c] == 'O':
                return False
            f += df
            c += dc
    return True

def turno_usuario(tab_ord, tab_disp):
    while True:
        pos = coord_a_pos(input("Introduce tu jugada (ej. A5): "))
        if pos is None:
            print("Coordenada no válida. Usa una letra de la A a la J y un número del 1 al 10.")
        elif tab_disp[pos[0]][pos[1]] != '-':
            print("Ya has disparado ahí. Prueba otra casilla.")
        else:
            break

    fila, col = pos
    if tab_ord[fila][col] == 'O':
        tab_ord[fila][col] = 'X'
        tab_disp[fila][col] = 'X'
        if barco_hundido(tab_ord, fila, col):
            print("¡Tocado y hundido!")
        else:
            print("¡Tocado!")
        return True

    tab_disp[fila][col] = '+'
    print("Agua. Has fallado.")
    return False


def crear_pendientes():
    pdt = []  # Lista de coordenadas pendientes donde disparar
    for i in range(10):
        for j in range(10):
            pdt.append((i, j))
    return pdt

def candidatos(impactos, pdt):
    if len(impactos) == 1:
        fila, col = impactos[0]
        posibles = [(fila - 1, col), (fila + 1, col), (fila, col - 1), (fila, col + 1)]
    else:
        filas = [p[0] for p in impactos]
        cols = [p[1] for p in impactos]
        if min(filas) == max(filas):   # barco horizontal: probar los dos extremos
            posibles = [(filas[0], min(cols) - 1), (filas[0], max(cols) + 1)]
        else:                          # barco vertical
            posibles = [(min(filas) - 1, cols[0]), (max(filas) + 1, cols[0])]
    return [p for p in posibles if p in pdt]

def descartar(pdt, fila, col):
    if (fila, col) in pdt:
        pdt.remove((fila, col))

def descartar_alrededor(pdt, celdas):
    for fila, col in celdas:
        for df in range(-1, 2):
            for dc in range(-1, 2):
                descartar(pdt, fila + df, col + dc)

def descartar_diagonales(pdt, fila, col):
    for df, dc in [(-1, -1), (-1, 1), (1, -1), (1, 1)]:
        descartar(pdt, fila + df, col + dc)

def elegir_disparo(pdt, impactos):
    cand = []
    if impactos:
        cand = candidatos(impactos, pdt)
    if cand:
        disparo = cand[random.randint(0, len(cand) - 1)]
        pdt.remove(disparo)
        return disparo
    n = len(pdt)
    p = random.randint(0, n - 1)
    return pdt.pop(p)  # Se borra la tupla escogida de la lista

def turno_ordenador(pdt, impactos, tab_rival):
    fila, col = elegir_disparo(pdt, impactos)
    print("Ahora tiro yo:", pos_a_coord(fila, col))

    resp = input("¿Cómo ha resultado mi disparo (A:agua, T:tocado, H:hundido)?: ").strip().upper()
    while resp not in ('A', 'T', 'H'):
        resp = input("Responde A, T o H: ").strip().upper()

    if resp == 'A':
        tab_rival[fila][col] = '+'
        print("Vaya, agua.")
        return False

    tab_rival[fila][col] = 'X'
    impactos.append((fila, col))
    if resp == 'T':
        descartar_diagonales(pdt, fila, col)
        print("Jaja, voy a por ti")
    else:
        descartar_alrededor(pdt, impactos)
        impactos.clear()
        print("¡Uno menos!")
    return True

def main():
    print("Bienvenido a Hundir la Flota!!!")
    print("Voy a distribuir mis barcos ....")
    tab_ord = crear_tablero()     # mis barcos
    poner_barcos(tab_ord)
    tab_disp = crear_tablero()    # disparos del usuario (+ agua, X tocado)
    tab_rival = crear_tablero()   # lo que sé del tablero del usuario
    pdt = crear_pendientes()
    impactos = []                 # casillas tocadas del barco que estoy intentando hundir
    tocados_usuario = 0
    tocados_ord = 0
    print("Ya está. Podemos empezar:")

    while True:
        imprimir_tablero(tab_ord)
        imprimir_tablero(tab_disp)

        if turno_usuario(tab_ord, tab_disp):
            tocados_usuario += 1
            if tocados_usuario == TOTAL_CASILLAS:
                imprimir_tablero(tab_disp)
                print("¡Has hundido toda mi flota! Has ganado.")
                break

        if not pdt:
            print("No me quedan casillas donde disparar. ¿Seguro que has respondido bien?")
            break

        if turno_ordenador(pdt, impactos, tab_rival):
            tocados_ord += 1
            if tocados_ord == TOTAL_CASILLAS:
                print("¡He hundido toda tu flota! He ganado.")
                print("Así veía yo tu tablero:")
                imprimir_tablero(tab_rival)
                break


if __name__ == "__main__":
    main()
