import { useState } from 'react'
import { motion, AnimatePresence, useReducedMotion } from 'framer-motion'
import { CaretDownIcon, QuestionIcon } from '@phosphor-icons/react'

/*
 * The question ledger. Two panels that talk to each other: a sticky
 * index of numbered tiles on the left, the questions as a ledger on
 * the right. Every question owns one solid colour — no gradients —
 * and the open row wears it: a tinted band, an accent bar, a filled
 * tile and an accent question. Clicking a tile opens and scrolls to
 * its question.
 */

const ACCENTS = [
  {
    chip: 'bg-blue-600',
    bar: 'bg-blue-600',
    tint: 'bg-blue-50/70',
    qOpen: 'text-blue-700',
    btn: 'border-blue-600 bg-blue-600 text-white'
  },
  {
    chip: 'bg-emerald-600',
    bar: 'bg-emerald-600',
    tint: 'bg-emerald-50/70',
    qOpen: 'text-emerald-700',
    btn: 'border-emerald-600 bg-emerald-600 text-white'
  },
  {
    chip: 'bg-amber-500',
    bar: 'bg-amber-500',
    tint: 'bg-amber-50/80',
    qOpen: 'text-amber-700',
    btn: 'border-amber-500 bg-amber-500 text-white'
  },
  {
    chip: 'bg-sky-600',
    bar: 'bg-sky-600',
    tint: 'bg-sky-50/70',
    qOpen: 'text-sky-700',
    btn: 'border-sky-600 bg-sky-600 text-white'
  },
  {
    chip: 'bg-rose-500',
    bar: 'bg-rose-500',
    tint: 'bg-rose-50/70',
    qOpen: 'text-rose-700',
    btn: 'border-rose-500 bg-rose-500 text-white'
  },
  {
    chip: 'bg-teal-600',
    bar: 'bg-teal-600',
    tint: 'bg-teal-50/70',
    qOpen: 'text-teal-700',
    btn: 'border-teal-600 bg-teal-600 text-white'
  },
  {
    chip: 'bg-orange-500',
    bar: 'bg-orange-500',
    tint: 'bg-orange-50/80',
    qOpen: 'text-orange-700',
    btn: 'border-orange-500 bg-orange-500 text-white'
  },
  {
    chip: 'bg-cyan-600',
    bar: 'bg-cyan-600',
    tint: 'bg-cyan-50/70',
    qOpen: 'text-cyan-700',
    btn: 'border-cyan-600 bg-cyan-600 text-white'
  },
  {
    chip: 'bg-slate-800',
    bar: 'bg-slate-800',
    tint: 'bg-slate-100/80',
    qOpen: 'text-slate-900',
    btn: 'border-slate-800 bg-slate-800 text-white'
  }
]

function FAQSection() {
  const [openIndex, setOpenIndex] = useState(0)
  const shouldReduceMotion = useReducedMotion()

  const faqs = [
    {
      q: 'What is RouteMin?',
      a: 'RouteMin is a transportation optimization platform that helps plan cost-efficient shipments between factories and warehouses. It uses transportation costs, supply, demand, and route constraints to generate optimized shipment allocations.'
    },

    {
      q: 'Which algorithms does RouteMin support?',
      a: 'RouteMin supports three methods for generating the Initial Basic Feasible Solution: North-West Corner Rule (NWCR), Least Cost Method (LCM), and Vogel’s Approximation Method (VAM). After the initial solution is generated, RouteMin uses the MODI method to test and improve the solution toward minimum transportation cost.'
    },

    {
      q: 'Which algorithm should I choose?',
      a: 'VAM is the default algorithm in RouteMin because it generally produces a high-quality initial feasible solution by considering row and column penalties. NWCR is simple and fast but does not consider transportation costs, while LCM prioritizes lower-cost routes during allocation.'
    },

    {
      q: 'Does RouteMin support restricted routes?',
      a: 'Yes. You can mark specific factory-to-warehouse routes as restricted in the transportation cost matrix. Restricted routes are excluded from shipment allocation during optimization.'
    },

    {
      q: 'What happens when supply and demand are not equal?',
      a: 'RouteMin automatically balances the transportation problem before optimization. If total supply is greater than total demand, a dummy warehouse is created for the excess supply. If total demand is greater than total supply, a dummy factory is created for the excess demand.'
    },

    {
      q: 'How does RouteMin determine the optimal solution?',
      a: 'After generating the initial feasible solution, RouteMin uses the Modified Distribution Method (MODI). It calculates row and column potentials and opportunity costs. If an unallocated route has a negative opportunity cost, the allocation can be improved. The process continues until all opportunity costs satisfy the optimality condition.'
    },

    {
      q: 'Can I see the allocation details after optimization?',
      a: 'Yes. The results screen provides the shipment plan, total optimized transportation cost, savings, allocation details, route-level allocations, and cost analysis.'
    },

    {
      q: 'Can I download my optimization reports?',
      a: 'Yes. RouteMin provides transportation plan, cost analysis, and optimization summary reports. Reports can be exported in PDF and Excel formats.'
    },

    {
      q: 'Can I access previous optimization runs?',
      a: 'Yes. RouteMin maintains optimization run history, including the selected algorithm, execution details, costs, savings, status, and generated results.'
    }
  ]

  const toggleFAQ = index => {
    setOpenIndex(prev => (prev === index ? null : index))
  }

  /*
   * The index answers: click a tile, its question opens and the
   * ledger scrolls it into view.
   */

  const jumpTo = index => {
    setOpenIndex(index)

    requestAnimationFrame(() => {
      document
        .getElementById(`faq-row-${index}`)
        ?.scrollIntoView({
          behavior: shouldReduceMotion ? 'auto' : 'smooth',
          block: 'nearest'
        })
    })
  }

  return (
    <section
      id='faq'
      className='
        relative
        overflow-hidden
        border-b
        border-slate-200
        bg-white
        text-slate-950
      '
    >
      <div
        className='
          mx-auto
          max-w-[1100px]
          px-6
          py-20

          sm:px-8
          sm:py-24

          lg:px-12
          lg:py-28
        '
      >
        <div className='grid gap-12 lg:grid-cols-12 lg:gap-14'>
          {/* =====================================================
              LEFT: THE INDEX (sticky on desktop)
          ===================================================== */}

          <div className='lg:col-span-4'>
            <div className='lg:sticky lg:top-28'>
              <h2
                className='
                  text-[2.7rem]
                  font-semibold
                  leading-[0.98]
                  tracking-[-0.045em]
                  text-slate-950
                  sm:text-[3.2rem] font-["Pacifico"] lg:text-[3.7rem]
                '
              >
                FAQ
              </h2>

              <div
                aria-hidden='true'
                className='mt-5 h-1 w-16 rounded-full bg-blue-600'
              />

              <p
                className='
                  mt-5
                  max-w-[26ch]
                  text-sm
                  leading-6
                  text-slate-500
                '
              >
                Algorithms, balancing, restricted routes and reports — nine
                short answers.
              </p>

              {/* The index: one tile per question, in its question's colour */}

              <div
                role='group'
                aria-label='Question index'
                className='
                  mt-8
                  flex
                  flex-wrap
                  gap-2
                '
              >
                {faqs.map((_, index) => {
                  const accent = ACCENTS[index % ACCENTS.length]
                  const isActive = openIndex === index

                  return (
                    <button
                      key={index}
                      type='button'
                      onClick={() => jumpTo(index)}
                      aria-pressed={isActive}
                      aria-label={`Open question ${index + 1}`}
                      className={`
                        h-9
                        w-11
                        cursor-pointer
                        rounded-lg
                        border
                        font-mono
                        text-[11px]
                        font-bold
                        transition-all
                        duration-150
                        ease-rm

                        ${
                          isActive
                            ? `${accent.chip} border-transparent text-white shadow-sm`
                            : 'border-slate-200 bg-white text-slate-500 hover:border-slate-300 hover:text-slate-900'
                        }
                      `}
                    >
                      {String(index + 1).padStart(2, '0')}
                    </button>
                  )
                })}
              </div>
            </div>
          </div>

          {/* =====================================================
              RIGHT: THE LEDGER
          ===================================================== */}

          <div className='lg:col-span-8'>
            <div className='border-t border-slate-200'>
              {faqs.map((faq, index) => {
                const isOpen = openIndex === index
                const accent = ACCENTS[index % ACCENTS.length]

                return (
                  <div
                    key={faq.q}
                    id={`faq-row-${index}`}
                    className={`
                      relative
                      scroll-mt-28
                      border-b
                      border-slate-200
                      transition-colors
                      duration-200
                      ease-rm

                      ${isOpen ? accent.tint : 'hover:bg-slate-50'}
                    `}
                  >
                    {/* The open row's colour, drawn down its left edge */}

                    {isOpen && (
                      <span
                        aria-hidden='true'
                        className={`absolute bottom-0 left-0 top-0 w-[3px] ${accent.bar}`}
                      />
                    )}

                    {/* =================================================
                        QUESTION
                    ================================================= */}

                    <button
                      type='button'
                      onClick={() => toggleFAQ(index)}
                      aria-expanded={isOpen}
                      className='
                        group
                        relative
                        flex
                        w-full
                        cursor-pointer
                        items-center
                        justify-between
                        gap-4
                        py-5
                        pl-5
                        pr-5
                        text-left

                        sm:gap-6
                        sm:py-6
                        sm:pl-6
                      '
                    >
                      <div className='flex min-w-0 items-center gap-4 sm:gap-5'>
                        {/* The row's tile — echoes the index on the left */}

                        <span
                          className={`
                            hidden
                            h-9
                            w-11
                            shrink-0
                            items-center
                            justify-center
                            rounded-lg
                            border
                            font-mono
                            text-[11px]
                            font-bold
                            transition-all
                            duration-150
                            ease-rm

                            sm:flex

                            ${
                              isOpen
                                ? `${accent.chip} border-transparent text-white shadow-sm`
                                : 'border-slate-200 bg-white text-slate-400 group-hover:border-slate-300 group-hover:text-slate-700'
                            }
                          `}
                        >
                          {String(index + 1).padStart(2, '0')}
                        </span>

                        {/* Question */}

                        <span
                          className={`
                            text-base
                            font-semibold
                            tracking-tight
                            transition-colors
                            duration-150
                            sm:text-lg

                            ${
                              isOpen
                                ? accent.qOpen
                                : 'text-slate-700 group-hover:text-slate-950'
                            }
                          `}
                        >
                          {faq.q}
                        </span>
                      </div>

                      {/* =================================================
                          ICON
                      ================================================= */}

                      <span
                        className={`
                          flex
                          h-9
                          w-9
                          shrink-0
                          items-center
                          justify-center
                          rounded-full
                          border
                          transition-all
                          duration-300
                          ease-rm

                          ${
                            isOpen
                              ? `rotate-180 ${accent.btn}`
                              : 'border-slate-200 bg-white text-slate-500 group-hover:border-slate-300 group-hover:text-slate-900'
                          }
                        `}
                      >
                        <CaretDownIcon size={16} weight='bold' />
                      </span>
                    </button>

                    {/* =================================================
                        ANSWER
                    ================================================= */}

                    <AnimatePresence initial={false}>
                      {isOpen && (
                        <motion.div
                          initial={{
                            height: 0,
                            opacity: 0
                          }}
                          animate={{
                            height: 'auto',
                            opacity: 1
                          }}
                          exit={{
                            height: 0,
                            opacity: 0
                          }}
                          transition={{
                            duration: shouldReduceMotion ? 0 : 0.35,
                            ease: [0.22, 1, 0.36, 1]
                          }}
                          className='overflow-hidden'
                        >
                          <div
                            className='
                              pb-7
                              pl-5
                              pr-5

                              sm:pl-16
                              sm:pr-16
                            '
                          >
                            <p
                              className='
                                max-w-3xl
                                text-sm
                                font-normal
                                leading-7
                                text-slate-600
                              '
                            >
                              {faq.a}
                            </p>
                          </div>
                        </motion.div>
                      )}
                    </AnimatePresence>
                  </div>
                )
              })}
            </div>

            {/* =====================================================
                BOTTOM NOTE
            ===================================================== */}

            <div
              className='
                mt-8
                flex
                items-center
                gap-3
                text-xs
                font-medium
                text-slate-400
              '
            >
              <QuestionIcon size={15} weight='duotone' className='text-blue-600' />

              <span>Still have a question about RouteMin?</span>
            </div>
          </div>
        </div>
      </div>
    </section>
  )
}

export default FAQSection
