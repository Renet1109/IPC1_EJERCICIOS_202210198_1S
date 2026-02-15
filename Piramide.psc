Algoritmo Piramide
	Definir x, z, i Como Entero
	Definir espacio, asterisco Como Cadena
	Definir nivel Como Entero
	Escribir 'Ingrese de cuantos niveles quiere su piramide de asteriscos'
	Leer nivel
	Para i<-1 Hasta nivel Con Paso 1 Hacer
		espacio <- ''
		asterisco <- ''
		Para x<-1 Hasta nivel-i Con Paso 1 Hacer
			espacio <- espacio+' '
		FinPara
		Para z<-1 Hasta (2*i-1) Con Paso 1 Hacer
			asterisco <- asterisco+'*'
		FinPara
		Escribir espacio, asterisco
	FinPara
FinAlgoritmo
