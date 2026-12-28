const features = [
  {
    icon: "⌕",
    title: "Log Analysis",
    description:
      "Inspect Minecraft logs and understand what's happening behind the scenes.",
    tag: "CORE FEATURE",
  },
  {
    icon: "⚠",
    title: "Crash Detection",
    description:
      "Identify errors, trace crash causes, and find possible solutions.",
    tag: "TROUBLESHOOTING",
  },
  {
    icon: "▦",
    title: "Mod Management",
    description:
      "Explore your installed mods and discover useful information.",
    tag: "MOD TOOLS",
  },
];

export default function Home() {
  return (
    <main className="min-h-screen overflow-hidden bg-[#080d17] text-white">
      <nav className="mx-auto flex max-w-7xl items-center justify-between px-6 py-6">
        <a href="/" className="flex items-center gap-3">
          <div className="flex h-11 w-11 items-center justify-center rounded-xl bg-emerald-400 text-xl font-black text-[#08120e]">
            M
          </div>
          <div>
            <p className="font-bold tracking-wide">MINECRAFT</p>
            <p className="text-xs tracking-[0.22em] text-emerald-400">
              FILE ANALYZER
            </p>
          </div>
        </a>

        <div className="hidden items-center gap-8 text-sm text-slate-300 sm:flex">
          <a href="#features" className="transition hover:text-emerald-400">
            Features
          </a>
          <a href="#about" className="transition hover:text-emerald-400">
            About
          </a>
        </div>

        <a
          href="#account"
          className="rounded-lg border border-emerald-400/50 px-5 py-2.5 text-sm font-semibold text-emerald-300 transition hover:bg-emerald-400 hover:text-black"
        >
          Player Login
        </a>
      </nav>

      <section className="relative mx-auto max-w-7xl px-6 pb-28 pt-24 text-center">
        <div className="pointer-events-none absolute left-1/2 top-10 -z-0 h-80 w-80 -translate-x-1/2 rounded-full bg-emerald-500/10 blur-[100px]" />

        <div className="relative">
          <div className="mb-8 inline-flex items-center gap-2 rounded-full border border-emerald-400/20 bg-emerald-400/5 px-4 py-2 text-xs font-semibold tracking-widest text-emerald-300">
            <span className="h-2 w-2 rounded-full bg-emerald-400" />
            BUILT FOR MINECRAFT PLAYERS
          </div>

          <h1 className="mx-auto max-w-4xl text-5xl font-black leading-tight tracking-tight sm:text-7xl">
            YOUR MINECRAFT
            <br />
            <span className="text-emerald-400">FILES, UNDERSTOOD.</span>
          </h1>

          <p className="mx-auto mt-7 max-w-2xl text-base leading-8 text-slate-400 sm:text-lg">
            Analyze logs. Investigate crashes. Understand your mods.
            Make Minecraft troubleshooting easier.
          </p>

          <div className="mt-10 flex flex-col justify-center gap-4 sm:flex-row">
            <a
              href="#features"
              className="rounded-xl bg-emerald-400 px-8 py-4 font-bold text-[#07120d] transition hover:bg-emerald-300"
            >
              Explore Features →
            </a>
            <a
              href="#about"
              className="rounded-xl border border-white/15 px-8 py-4 font-semibold text-white transition hover:border-emerald-400/60"
            >
              Learn More
            </a>
          </div>
        </div>

        <div className="mx-auto mt-20 grid max-w-3xl grid-cols-3 gap-3">
          {[
            ["01", "ANALYZE"],
            ["02", "IDENTIFY"],
            ["03", "UNDERSTAND"],
          ].map(([number, label]) => (
            <div
              key={number}
              className="rounded-xl border border-white/10 bg-white/[0.03] p-5"
            >
              <p className="text-2xl font-black text-emerald-400">{number}</p>
              <p className="mt-2 text-[10px] font-bold tracking-widest text-slate-400 sm:text-xs">
                {label}
              </p>
            </div>
          ))}
        </div>
      </section>

      <section id="features" className="border-t border-white/10 bg-[#0b1220] px-6 py-24">
        <div className="mx-auto max-w-7xl">
          <div className="mb-12">
            <p className="text-xs font-bold tracking-[0.25em] text-emerald-400">
              WHAT YOU CAN DO
            </p>
            <h2 className="mt-4 text-3xl font-black sm:text-4xl">
              TOOLS FOR YOUR MINECRAFT WORLD.
            </h2>
            <p className="mt-4 max-w-xl leading-7 text-slate-400">
              A growing collection of tools designed to help players
              understand and manage their Minecraft installations.
            </p>
          </div>

          <div className="grid gap-5 md:grid-cols-3">
            {features.map((feature) => (
              <article
                key={feature.title}
                className="rounded-2xl border border-white/10 bg-[#101a2b] p-7 transition hover:-translate-y-1 hover:border-emerald-400/50"
              >
                <div className="mb-8 flex h-12 w-12 items-center justify-center rounded-xl bg-emerald-400/10 text-3xl text-emerald-400">
                  {feature.icon}
                </div>
                <p className="text-[10px] font-bold tracking-[0.2em] text-emerald-400">
                  {feature.tag}
                </p>
                <h3 className="mt-3 text-xl font-bold">{feature.title}</h3>
                <p className="mt-4 leading-7 text-slate-400">
                  {feature.description}
                </p>
              </article>
            ))}
          </div>
        </div>
      </section>

      <section id="about" className="px-6 py-24 text-center">
        <p className="text-xs font-bold tracking-[0.25em] text-emerald-400">
          ONE PROJECT. TWO PLATFORMS.
        </p>
        <h2 className="mt-5 text-3xl font-black sm:text-4xl">
          FROM YOUR GAME TO YOUR DASHBOARD.
        </h2>
        <p className="mx-auto mt-5 max-w-2xl leading-8 text-slate-400">
          Minecraft File Analyzer is being developed as a Fabric mod and a
          companion website. Our goal is to bring useful Minecraft
          troubleshooting tools together in one place.
        </p>
      </section>

      <section id="account" className="border-t border-white/10 bg-[#0b1220] px-6 py-16 text-center">
        <h2 className="text-2xl font-black">YOUR DASHBOARD IS COMING.</h2>
        <p className="mt-3 text-slate-400">
          Player accounts and secure log management are planned for a future release.
        </p>
        <p className="mt-8 text-xs font-semibold tracking-widest text-emerald-400">
          MINECRAFT FILE ANALYZER
        </p>
      </section>

      <footer className="border-t border-white/10 px-6 py-7 text-center text-xs text-slate-500">
        © 2026 Minecraft File Analyzer. An independent community project.
        Not affiliated with Mojang or Microsoft.
      </footer>
    </main>
  );
}
