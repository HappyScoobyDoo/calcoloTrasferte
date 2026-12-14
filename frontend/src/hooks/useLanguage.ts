import { useTranslation } from 'react-i18next'

export function useLanguage() {
  const { i18n } = useTranslation()

  const changeLanguage = (lang: string) => {
    void i18n.changeLanguage(lang)
  }

  return {
    currentLanguage: i18n.resolvedLanguage ?? i18n.language,
    changeLanguage,
  }
}