import { describe, it, expect } from 'vitest'
import counterReducer, { incremented, decremented, reset } from './counterSlice'

describe('counterSlice', () => {
  const initialState = { value: 0 }

  it('handleggia incremented', () => {
    expect(counterReducer(initialState, incremented())).toEqual({ value: 1 })
  })

  it('handleggia decremented', () => {
    expect(counterReducer(initialState, decremented())).toEqual({ value: -1 })
  })

  it('handleggia reset', () => {
    const state = { value: 42 }
    expect(counterReducer(state, reset())).toEqual(initialState)
  })
})