import { Sparkle, Warning } from '@phosphor-icons/react'

import prblmimg1 from './Assets/prblm1.png'
import prblmimg2 from './Assets/prblm2.png'
import prblmimg3 from './Assets/prblm3.png'
import prblmimg4 from './Assets/prblm4.png'

/*
 * The four costs, told as a route: each problem is a stop along a
 * vertical spine, its image glowing in its own colour (blue, emerald,
 * amber, sky) and its row alternating sides of the line. The content
 * stands whole without motion; only the hover layer answers.
 */

const PROBLEMS = [
  {
    number: '01',
    category: 'Manual Planning',
    title: 'Still planning shipments in spreadsheets?',
    description:
      'Balancing factory supply, warehouse demand, and shipment quantities manually takes time and leaves room for calculation errors.',
    image: prblmimg1,
    tags: ['RouteMin automates the transportation planning process.']
  },
  {
    number: '02',
    category: 'Transportation Cost',
    title: 'The cheapest route isn’t always obvious.',
    description:
      'With multiple factories, warehouses, and transportation costs, choosing routes manually can lead to inefficient shipment allocations and higher costs.',
    image: prblmimg2,
    tags: ['RouteMin finds a minimum-cost transportation plan.']
  },
  {
    number: '03',
    category: 'Supply & Demand',
    title: 'When supply changes, your plan changes with it.',
    description:
      'A change in factory supply or warehouse demand can require the entire allocation plan to be recalculated.',
    image: prblmimg3,
    tags: ['RouteMin balances the transportation problem before generating the plan.']
  },
  {
    number: '04',
    category: 'Decision Visibility',
    title: 'Can you explain why this plan is the best one?',
    description:
      'Comparing transportation options manually makes it difficult to understand allocation decisions, costs, and whether the solution has reached optimality.',
    image: prblmimg4,
    tags: ['RouteMin provides allocation details, cost analysis, optimization statistics, and reports.']
  }
]

const ACCENTS = [
  {
    glow: 'bg-blue-500/25',
    ring: 'ring-blue-200/80',
    dot: 'border-blue-500',
    badge: 'text-blue-700',
    category: 'border-blue-200/60 bg-blue-50 text-blue-700',
    tag: 'text-blue-600'
  },
  {
    glow: 'bg-emerald-500/25',
    ring: 'ring-emerald-200/80',
    dot: 'border-emerald-500',
    badge: 'text-emerald-700',
    category: 'border-emerald-200/60 bg-emerald-50 text-emerald-700',
    tag: 'text-emerald-600'
  },
  {
    glow: 'bg-amber-500/25',
    ring: 'ring-amber-200/80',
    dot: 'border-amber-500',
    badge: 'text-amber-700',
    category: 'border-amber-200/60 bg-amber-50 text-amber-700',
    tag: 'text-amber-600'
  },
  {
    glow: 'bg-sky-500/25',
    ring: 'ring-sky-200/80',
    dot: 'border-sky-500',
    badge: 'text-sky-700',
    category: 'border-sky-200/60 bg-sky-50 text-sky-700',
    tag: 'text-sky-600'
  }
]

function ProblemRow({ prob, idx }) {
  const accent = ACCENTS[idx % ACCENTS.length]
  const imageLeft = idx % 2 === 0

  return (
    <div className='relative grid items-center gap-8 py-8 sm:gap-10 sm:py-10 lg:grid-cols-2 lg:gap-20 lg:py-14'>
      {/* The stop on the spine */}

      <span
        aria-hidden='true'
        className={`
          absolute left-1/2 top-1/2 z-10 hidden h-4 w-4 -translate-x-1/2
          -translate-y-1/2 rounded-full border-[3px] bg-white shadow-sm
          lg:block ${accent.dot}
        `}
      />

      {/* The problem, seen */}

      <div className={`relative ${imageLeft ? '' : 'lg:order-2'}`}>
        {/* The colour the problem sits on */}

        <div
          aria-hidden='true'
          className={`
            absolute -inset-5 rounded-[2rem] blur-2xl transition-opacity
            duration-500 ${accent.glow}
          `}
        />

        <div
          className={`
            group relative h-[240px] overflow-hidden rounded-3xl border
            border-slate-200/80 bg-white shadow-xl shadow-slate-900/5
            ring-1 sm:h-[300px] lg:h-[360px] ${accent.ring}
          `}
        >
          <img
            src={prob.image}
            alt={prob.title}
            className='
              h-full w-full select-none rounded-3xl object-cover
              object-center transition-transform duration-[600ms]
              ease-rm group-hover:scale-[1.03]
            '
          />

          <div className='pointer-events-none absolute inset-0 bg-slate-950/5' />

          {/* The stop's number, floating on the frame */}

          <span
            className={`
              absolute left-4 top-4 rounded-xl bg-white/95 px-3.5 py-1.5
              font-mono text-sm font-extrabold shadow-lg
              shadow-slate-900/10 backdrop-blur-sm ${accent.badge}
            `}
          >
            {prob.number}
          </span>
        </div>
      </div>

      {/* The problem, read */}

      <div
        className={`
          flex flex-col items-start gap-4 text-left
          ${imageLeft ? '' : 'lg:order-1 lg:items-end lg:text-right'}
        `}
      >
        <span
          className={`
            inline-flex items-center gap-2 rounded-full border px-3 py-1
            text-[11px] font-bold uppercase tracking-widest
            ${accent.category}
          `}
        >
          {prob.category}
        </span>

        <h3 className='max-w-[22ch] text-2xl font-extrabold leading-tight tracking-tight text-slate-900 sm:text-3xl lg:text-4xl'>
          {prob.title}
        </h3>

        <p className='max-w-xl text-sm leading-relaxed text-slate-600 sm:text-base'>
          {prob.description}
        </p>

        <div className='flex flex-col items-start gap-2 pt-2'>
          <span className='text-[10px] font-extrabold uppercase tracking-wider text-slate-400'>
            RouteMin Solution
          </span>

          {prob.tags.map((tag) => (
            <span
              key={tag}
              className={`
                inline-flex items-center gap-1.5 rounded-full border
                border-slate-200/90 bg-white px-4 py-1.5 text-xs font-semibold
                text-slate-700 shadow-2xs transition-colors hover:border-slate-300
                ${accent.tag}
              `}
            >
              <Sparkle size={13} weight='fill' className={accent.tag} />
              {tag}
            </span>
          ))}
        </div>
      </div>
    </div>
  )
}

function ProblemSection() {
  return (
    <section
      id='problem'
      className='
        relative overflow-hidden border-b border-slate-200/80 bg-white
        py-20 text-slate-900 scroll-mt-24 lg:py-28
      '
    >
      <div className='mx-auto max-w-7xl px-5 sm:px-8 lg:px-12'>
        {/* =====================================================
            SECTION HEADER
        ===================================================== */}

        <div className='mb-14 max-w-3xl text-left lg:mb-10'>
          <div className='mb-4 inline-flex items-center gap-2 rounded-full border border-blue-200 bg-blue-50 px-3.5 py-1 text-xs font-semibold text-blue-700 shadow-2xs'>
            <Warning size={15} weight='fill' className='text-blue-600' />
            <span>The Logistics Challenge</span>
          </div>

          <h2 className='text-3xl font-extrabold leading-tight tracking-tight text-slate-900 sm:text-4xl lg:text-5xl'>
            Transportation Planning Shouldn't Be{' '}
            <span className='text-blue-600'>This Hard.</span>
          </h2>

          <p className='mt-4 text-sm font-normal leading-relaxed text-slate-600 sm:text-base lg:text-lg'>
            Explore how RouteMin replaces manual spreadsheet errors,
            unoptimized freight costs, and supply chain bottlenecks with
            mathematically verified transportation planning.
          </p>
        </div>

        {/* =====================================================
            THE ROUTE: four stops along one spine
        ===================================================== */}

        <div className='relative'>
          {/* The spine the stops sit on */}

          <div
            aria-hidden='true'
            className='
              absolute bottom-8 left-1/2 top-8 hidden w-px -translate-x-1/2
              bg-slate-200
              lg:block
            '
          />

          {PROBLEMS.map((prob, idx) => (
            <ProblemRow key={prob.number} prob={prob} idx={idx} />
          ))}
        </div>
      </div>
    </section>
  )
}

export default ProblemSection
