import {
    filterByName,
    isValidName,
    toApiColor,
    toPickerColor,
    isActionFailure,
    handleResponse
} from '@/js/utils'

describe('filterByName', () => {
    const items = [{ name: 'Living' }, { name: 'cocina' }, { name: 'Lámpara del living' }]

    it('ignora mayúsculas en el texto y en los nombres', () => {
        expect(filterByName(items, 'LIV').map(i => i.name)).toEqual(['Living', 'Lámpara del living'])
        expect(filterByName(items, 'Cocina').map(i => i.name)).toEqual(['cocina'])
    })

    it('devuelve todo con el filtro vacío', () => {
        expect(filterByName(items, '')).toBe(items)
        expect(filterByName(items, '   ')).toBe(items)
        expect(filterByName(items, undefined)).toBe(items)
    })
})

describe('isValidName', () => {
    it('acepta entre 3 y 60 caracteres', () => {
        expect(isValidName('abc')).toBe(true)
        expect(isValidName('a'.repeat(60))).toBe(true)
    })

    it('rechaza nombres cortos, largos o que no son texto', () => {
        expect(isValidName('ab')).toBe(false)
        expect(isValidName('a'.repeat(61))).toBe(false)
        expect(isValidName(undefined)).toBe(false)
    })
})

describe('colores', () => {
    it('pasa el color del picker al formato de la API', () => {
        expect(toApiColor('#ff00aa')).toBe('FF00AA')
        expect(toApiColor('#FF00AAFF')).toBe('FF00AA')
    })

    it('pasa el color de la API al formato del picker', () => {
        expect(toPickerColor('ff00aa')).toBe('#FF00AA')
        expect(toPickerColor('#FF00AA')).toBe('#FF00AA')
        expect(toPickerColor(undefined)).toBe('#FFFFFF')
        expect(toPickerColor('rojo')).toBe('#FFFFFF')
    })
})

describe('respuestas de la API', () => {
    it('detecta las acciones que fallaron', () => {
        expect(isActionFailure(undefined)).toBe(true)
        expect(isActionFailure({ error: { code: 1 } })).toBe(true)
        expect(isActionFailure({ result: false })).toBe(true)
        expect(isActionFailure({ result: true })).toBe(false)
        expect(isActionFailure({ result: 'opened' })).toBe(false)
    })

    it('arma el mensaje aunque no haya respuesta', () => {
        expect(handleResponse(undefined).color).toBe('red darken-2')
        expect(handleResponse({ result: true }).color).toBe('indigo darken-1')
    })
})
