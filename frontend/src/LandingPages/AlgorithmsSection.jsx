import { useRef } from 'react'
import { motion, useScroll, useTransform, useSpring } from 'framer-motion'
import { CheckCircle, Compass, Brain, TrendDown } from '@phosphor-icons/react'

function AlgorithmsSection () {
  const targetRef = useRef(null)

  const { scrollYProgress } = useScroll({
    target: targetRef,
    offset: ['start 80%', 'end 25%']
  })

  /*
   * Smooth scroll progress.
   * This is intentionally soft so the cards don't feel
   * attached directly to the mouse wheel.
   */
  const smoothProgress = useSpring(scrollYProgress, {
    stiffness: 42,
    damping: 21,
    mass: 0.9
  })

  /*
   * The deal: the three methods start as a held hand — the sides out on
   * their own sides and turned, the hero tilted and low — and the deck
   * deals out into its three columns as the section scrolls in. Scrubbed
   * to the scrollbar, never a timed entrance.
   */

  const nwcrX = useTransform(
    smoothProgress,
    [0.05, 0.18, 0.38],
    ['112%', '30%', '0%']
  )

  const lcmX = useTransform(
    smoothProgress,
    [0.05, 0.18, 0.38],
    ['-112%', '-30%', '0%']
  )

  /*
   * The turn each card carries while it is dealt.
   */
  const nwcrRotate = useTransform(
    smoothProgress,
    [0.05, 0.22, 0.38],
    [-9, -2, 0]
  )

  const lcmRotate = useTransform(smoothProgress, [0.05, 0.22, 0.38], [9, 2, 0])

  /*
   * Dealt cards sit small until they land.
   */
  const nwcrScale = useTransform(
    smoothProgress,
    [0.05, 0.25, 0.38],
    [0.92, 0.98, 1]
  )

  const lcmScale = useTransform(
    smoothProgress,
    [0.05, 0.25, 0.38],
    [0.92, 0.98, 1]
  )

  /*
   * Side cards arrive from faint to full.
   */
  const sideOpacity = useTransform(
    smoothProgress,
    [0.05, 0.2, 0.38],
    [0.4, 0.8, 1]
  )

  /*
   * The hero engine rises out of the hand as the deck opens.
   */
  const vamY = useTransform(smoothProgress, [0.05, 0.25, 0.45], [56, 22, -10])

  /*
   * Small scale change for VAM.
   */
  const vamScale = useTransform(
    smoothProgress,
    [0.05, 0.25, 0.45],
    [0.94, 0.99, 1.02]
  )

  const vamRotate = useTransform(smoothProgress, [0.05, 0.3], [-5, 0])

  return (
    <section
      id='algorithms'
      ref={targetRef}
      className='
        relative
        overflow-hidden
        border-b
        border-slate-200/80
        bg-slate-50/90
        bg-grid-pattern
        py-24
        lg:py-20
      '
    >
      <div className='mx-auto max-w-7xl px-6 lg:px-8'>
        {/* HEADER */}

        <div
          className='
            mx-auto
            mb-16
            max-w-3xl
            text-center
          '
        >
          <h2
            className='
              text-3xl
              font-extrabold
              tracking-tight
              text-slate-900

              sm:text-4xl
              lg:text-5xl
              leading-tight
            '
          >
            Algorithms Built for{' '}
            <span className='text-blue-600'>Better Decisions</span>
          </h2>

          <p
            className='
              mt-4
              text-base
              leading-relaxed
              text-slate-600
              font-normal

              sm:text-lg
            '
          >
            RouteMin provides proven transportation algorithms for generating
            strong initial solutions before optimization.
          </p>
        </div>

        {/* ====================================================
            DESKTOP / TABLET CARD AREA
        ==================================================== */}

        <div
          className='
            relative
            grid
            gap-8
            lg:grid-cols-3
            items-stretch
            py-6
          '
        >
          {/* ==================================================
              NWCR
          ================================================== */}

          {/* ==================================================
              NWCR
          ================================================== */}

          <motion.div
            style={{
              x: nwcrX,
              rotateZ: nwcrRotate,
              scale: nwcrScale,
              opacity: sideOpacity
            }}
            whileHover={{
              y: -2
            }}
            transition={{
              duration: 0.18,
              ease: [0.2, 0.8, 0.2, 1]
            }}
            className='
              premium-gradient-border
              h-full
              p-7
              backdrop-blur-md
              flex
              flex-col
              justify-between
              min-h-[390px]
              group
              cursor-pointer
              hover:shadow-[0_12px_24px_-8px_rgba(15,23,42,0.10)]
            '
          >
            {/* Depth: the method's ghost code */}

            <div
              aria-hidden='true'
              className='pointer-events-none absolute inset-0 overflow-hidden rounded-[1.25rem]'
            >
              <span className='absolute -bottom-3 right-4 select-none font-mono text-6xl font-black leading-none tracking-tighter text-slate-950/[0.06]'>
                NWCR
              </span>
            </div>

            <div>
              <div
                className='
                  flex
                  items-center
                  justify-between
                  mb-5
                '
              >
                <div
                  className='
                    flex
                    h-12
                    w-12
                    items-center
                    justify-center
                    rounded-xl
                    bg-slate-800
                    text-white
                    shadow-sm
                  '
                >
                  <Compass size={26} weight='duotone' />
                </div>

                <span
                  className='
                    text-[10px]
                    font-extrabold
                    font-mono
                    text-slate-700
                    uppercase
                    tracking-widest
                    bg-slate-100/90
                    px-3
                    py-1
                    rounded-md
                    border
                    border-slate-200/90
                    shadow-2xs
                  '
                >
                  METHOD 01
                </span>
              </div>

              <h3
                className='
                  text-xl
                  font-extrabold
                  text-slate-900
                  transition-all
                  duration-500
                  group-hover:text-blue-600
                  group-hover:translate-x-1
                '
              >
                NWCR
              </h3>

              <p
                className='
                  text-xs
                  font-bold
                  text-slate-500
                  mt-0.5
                '
              >
                North-West Corner Rule
              </p>

              <p
                className='
                  mt-4
                  text-xs
                  text-slate-600
                  leading-relaxed
                  font-medium
                '
              >
                Simple and fast initial allocation method. Begins allocation at
                the top-left cell of the cost matrix.
              </p>

              <ul
                className='
                  mt-6
                  space-y-3
                  text-xs
                  text-slate-700
                  font-medium
                '
              >
                <li className='flex items-center gap-2.5'>
                  <CheckCircle
                    size={17}
                    weight='fill'
                    className='text-blue-600 shrink-0'
                  />
                  <span>Fast execution speed</span>
                </li>

                <li className='flex items-center gap-2.5'>
                  <CheckCircle
                    size={17}
                    weight='fill'
                    className='text-blue-600 shrink-0'
                  />
                  <span>Simple allocation logic</span>
                </li>

                <li className='flex items-center gap-2.5'>
                  <CheckCircle
                    size={17}
                    weight='fill'
                    className='text-blue-600 shrink-0'
                  />
                  <span>Ignores unit cost during initial allocation</span>
                </li>
              </ul>
            </div>
          </motion.div>

          {/* ==================================================
              VAM CENTER
          ================================================== */}

          <motion.div
            style={{
              y: vamY,
              scale: vamScale,
              rotateZ: vamRotate
            }}
            whileHover={{
              y: -2
            }}
            transition={{
              duration: 0.18,
              ease: [0.2, 0.8, 0.2, 1]
            }}
            className='
              premium-gradient-border-highlight
              h-full
              p-8
              backdrop-blur-xl
              relative
              z-20
              transform
              lg:-translate-y-3
              flex
              flex-col
              justify-between
              min-h-[430px]
              group
              cursor-pointer
              hover:shadow-[0_12px_24px_-8px_rgba(15,23,42,0.12)]
            '
          >
            {/* Depth: the hero engine's ghost code */}

            <div
              aria-hidden='true'
              className='pointer-events-none absolute inset-0 overflow-hidden rounded-[1.25rem]'
            >
              <span className='absolute -bottom-3 right-4 select-none font-mono text-6xl font-black leading-none tracking-tighter text-blue-600/[0.08]'>
                VAM
              </span>
            </div>

            {/* Recommended */}

            <div
              className='
                absolute
                -top-3.5
                left-1/2
                -translate-x-1/2
                bg-blue-600
                text-white
                text-[10px]
                font-extrabold
                px-4
                py-1
                rounded-full
                uppercase
                tracking-wider
                shadow-sm
                flex
                items-center
                gap-1.5
              '
            >
              Recommended
            </div>

            <div>
              <div
                className='
                  flex
                  items-center
                  justify-between
                  mb-5
                  mt-2
                '
              >
                <div
                  className='
                    flex
                    h-13
                    w-13
                    items-center
                    justify-center
                    rounded-xl
                    bg-blue-600
                    text-white
                    shadow-sm
                  '
                >
                  <Brain size={28} weight='duotone' />
                </div>

                <span
                  className='
                    text-[10px]
                    font-extrabold
                    font-mono
                    text-blue-700
                    bg-blue-50
                    px-3
                    py-1
                    rounded-md
                    border
                    border-blue-200/90
                    shadow-2xs
                  '
                >
                  HERO ENGINE
                </span>
              </div>

              <h3
                className='
                  text-2xl
                  font-black
                  text-slate-900
                  transition-all
                  duration-500
                  group-hover:text-blue-600
                  group-hover:translate-x-1
                '
              >
                VAM
              </h3>

              <p
                className='
                  text-xs
                  font-bold
                  text-blue-600
                  mt-0.5
                '
              >
                Vogel's Approximation Method
              </p>

              <p
                className='
                  mt-4
                  text-xs
                  sm:text-sm
                  text-slate-600
                  leading-relaxed
                  font-medium
                '
              >
                Generates a high-quality initial solution using row and column
                penalties to minimize cost deviation.
              </p>

              <ul
                className='
                  mt-6
                  space-y-3
                  text-xs
                  text-slate-800
                  font-semibold
                '
              >
                <li className='flex items-center gap-2.5'>
                  <CheckCircle
                    size={18}
                    weight='fill'
                    className='text-blue-600 shrink-0'
                  />
                  <span>Penalty-based cost allocation</span>
                </li>

                <li className='flex items-center gap-2.5'>
                  <CheckCircle
                    size={18}
                    weight='fill'
                    className='text-blue-600 shrink-0'
                  />
                  <span>Cost-aware initial solution</span>
                </li>

                <li className='flex items-center gap-2.5'>
                  <CheckCircle
                    size={18}
                    weight='fill'
                    className='text-blue-600 shrink-0'
                  />
                  <span>High-quality starting solution</span>
                </li>
              </ul>
            </div>
          </motion.div>

          {/* ==================================================
              LCM
          ================================================== */}

          <motion.div
            style={{
              x: lcmX,
              rotateZ: lcmRotate,
              scale: lcmScale,
              opacity: sideOpacity
            }}
            whileHover={{
              y: -2
            }}
            transition={{
              duration: 0.18,
              ease: [0.2, 0.8, 0.2, 1]
            }}
            className='
              premium-gradient-border
              h-full
              p-7
              backdrop-blur-md
              flex
              flex-col
              justify-between
              min-h-[390px]
              group
              cursor-pointer
              hover:shadow-[0_12px_24px_-8px_rgba(15,23,42,0.10)]
            '
          >
            {/* Depth: the method's ghost code */}

            <div
              aria-hidden='true'
              className='pointer-events-none absolute inset-0 overflow-hidden rounded-[1.25rem]'
            >
              <span className='absolute -bottom-3 right-4 select-none font-mono text-6xl font-black leading-none tracking-tighter text-emerald-950/[0.06]'>
                LCM
              </span>
            </div>

            <div>
              <div
                className='
                  flex
                  items-center
                  justify-between
                  mb-5
                '
              >
                <div
                  className='
                    flex
                    h-12
                    w-12
                    items-center
                    justify-center
                    rounded-xl
                    bg-emerald-600
                    text-white
                    shadow-sm
                  '
                >
                  <TrendDown size={26} weight='duotone' />
                </div>

                <span
                  className='
                    text-[10px]
                    font-extrabold
                    font-mono
                    text-emerald-700
                    uppercase
                    tracking-widest
                    bg-emerald-50/90
                    px-3
                    py-1
                    rounded-md
                    border
                    border-emerald-200/90
                    shadow-2xs
                  '
                >
                  METHOD 02
                </span>
              </div>

              <h3
                className='
                  text-xl
                  font-extrabold
                  text-slate-900
                  transition-all
                  duration-500
                  group-hover:text-emerald-600
                  group-hover:translate-x-1
                '
              >
                LCM
              </h3>

              <p
                className='
                  text-xs
                  font-bold
                  text-emerald-600
                  mt-0.5
                '
              >
                Least Cost Method
              </p>

              <p
                className='
                  mt-4
                  text-xs
                  text-slate-600
                  leading-relaxed
                  font-medium
                '
              >
                Allocates shipments beginning with the lowest
                transportation-cost routes across the matrix.
              </p>

              <ul
                className='
                  mt-6
                  space-y-3
                  text-xs
                  text-slate-700
                  font-medium
                '
              >
                <li className='flex items-center gap-2.5'>
                  <CheckCircle
                    size={17}
                    weight='fill'
                    className='text-emerald-600 shrink-0'
                  />
                  <span>Cost-aware allocation</span>
                </li>

                <li className='flex items-center gap-2.5'>
                  <CheckCircle
                    size={17}
                    weight='fill'
                    className='text-emerald-600 shrink-0'
                  />
                  <span>Selects lowest-cost cells first</span>
                </li>

                <li className='flex items-center gap-2.5'>
                  <CheckCircle
                    size={17}
                    weight='fill'
                    className='text-emerald-600 shrink-0'
                  />
                  <span>Improved initial feasible solution</span>
                </li>
              </ul>
            </div>
          </motion.div>
        </div>
      </div>
    </section>
  )
}

export default AlgorithmsSection
