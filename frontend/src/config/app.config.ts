export const APP_CONFIG = {
  name: import.meta.env.VITE_APP_NAME ?? 'Calcolo Trasferte',
  version: import.meta.env.VITE_APP_VERSION ?? '0.0.0',
  apiBaseUrl: import.meta.env.VITE_API_BASE_URL ?? '/api',
  defaultLocale: 'it',
  supportedLocales: ['it', 'en'],
} as const