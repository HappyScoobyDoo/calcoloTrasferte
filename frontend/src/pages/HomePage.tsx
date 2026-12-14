import { useTranslation } from 'react-i18next'

import { Button } from '@/components/ui/button'
import { useLanguage } from '@/hooks/useLanguage'
import { useAppDispatch, useAppSelector } from '@/redux/hooks'
import { decremented, incremented, reset } from '@/redux/counterSlice'

export function HomePage() {
  const { t } = useTranslation()
  const { currentLanguage, changeLanguage } = useLanguage()
  const count = useAppSelector((state) => state.counter.value)
  const dispatch = useAppDispatch()

  return (
    <main className="flex min-h-screen flex-col items-center justify-center gap-6 p-8">
      <h1 className="text-3xl font-bold">{t('home.title')}</h1>

      <div className="flex items-center gap-2">
        <span className="text-sm text-muted-foreground">{t('common.language')}:</span>
        <Button variant="outline" size="sm" onClick={() => changeLanguage('it')}>
          Italiano
        </Button>
        <Button variant="outline" size="sm" onClick={() => changeLanguage('en')}>
          English
        </Button>
        <span className="text-xs text-muted-foreground">({currentLanguage})</span>
      </div>

      <div className="flex flex-col items-center gap-4 rounded-lg border p-6">
        <p className="text-lg font-medium">{t('home.counter')}</p>
        <p className="text-4xl font-bold tabular-nums">{count}</p>
        <div className="flex gap-2">
          <Button onClick={() => dispatch(incremented())}>{t('home.increment')}</Button>
          <Button variant="secondary" onClick={() => dispatch(decremented())}>
            {t('home.decrement')}
          </Button>
          <Button variant="destructive" onClick={() => dispatch(reset())}>
            {t('home.reset')}
          </Button>
        </div>
      </div>
    </main>
  )
}