/*
 * Shared brand marks for the public site.
 * The logo is a flat route glyph in one solid color, and the kicker
 * pairs a solid route line with a dashed one - the RouteMin signature.
 */

export function LogoMark ({ className = '' }) {
  return (
    <span
      className={`grid shrink-0 place-items-center rounded-lg bg-blue-600 ${className}`}
    >
      <svg
        viewBox='0 0 24 24'
        fill='none'
        className='h-[62%] w-[62%]'
        aria-hidden='true'
      >
        <path
          d='M5 17.5c5 0 3.5-9.5 8-9.5 3.2 0 2.4 5.5 5.5 5.5'
          stroke='white'
          strokeWidth='2'
          strokeLinecap='round'
        />
        <circle cx='18.5' cy='13.5' r='1.7' fill='white' />
        <circle cx='5' cy='17.5' r='1.7' fill='white' />
      </svg>
    </span>
  )
}

export function Wordmark ({ className = '' }) {
  return (
    <span
      className={`text-lg font-medium leading-none tracking-tight text-slate-900 ${className}`}
    >
      Route<span className='text-blue-600'>Min</span>
    </span>
  )
}

export function Kicker ({ children }) {
  return (
    <div className='flex items-center gap-3'>
      <span className='flex items-center' aria-hidden='true'>
        <span className='h-px w-6 bg-blue-600' />
        <span className='h-px w-3 border-t border-dashed border-blue-300' />
      </span>
      <span className='text-xs font-medium text-slate-500'>{children}</span>
    </div>
  )
}
