; Generado por Generador_LCD
.MODEL SMALL
.STACK
.DATA

    MENSAJE DB 'awdw' ; LONG 4
    
.CODE
    MOV AX,@DATA
    MOV DS,AX
    
    
    MOV SI,0 ; INDICE
    MOV CX,4
    MOV DX,2040H ; PUERTO INICIAL
LABEL01:
    
    
    MOV AL,MENSAJE[SI]
    OUT DX,AL
    INC SI
    INC DX
    LOOP LABEL01
    
    MOV AX,4C00H
    INT 21H
END
