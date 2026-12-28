"use client";

import { useEffect, useState } from "react";
import { useRouter } from "next/navigation";
import { supabase } from "@/lib/supabase";

export default function DashboardPage() {
  const router = useRouter();
  const [email, setEmail] = useState("");
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    if (!supabase) {
      router.replace("/login");
      return;
    }

    supabase.auth.getUser().then(({ data, error }) => {
      if (error || !data.user) {
        router.replace("/login");
        return;
      }

      setEmail(data.user.email ?? "");
      setLoading(false);
    });
  }, [router]);

  async function handleLogout() {
    if (!supabase) return;

    await supabase.auth.signOut();
    router.replace("/login");
  }

  if (loading) {
    return (
      <main className="flex min-h-screen items-center justify-center bg-[#080d17] text-white">
        Loading dashboard...
      </main>
    );
  }

  return (
    <main className="min-h-screen bg-[#080d17] text-white">
      <nav className="flex items-center justify-between border-b border-white/10 px-6 py-5">
        <a href="/" className="font-black tracking-wide">
          MINECRAFT <span className="text-emerald-400">FILE ANALYZER</span>
        </a>

        <button
          onClick={handleLogout}
          className="rounded-lg border border-red-400/40 px-4 py-2 text-sm font-semibold text-red-300 hover:bg-red-400/10"
        >
          Log Out
        </button>
      </nav>

      <section className="mx-auto max-w-6xl px-6 py-16">
        <p className="text-sm font-bold tracking-widest text-emerald-400">
          PLAYER DASHBOARD
        </p>

        <h1 className="mt-4 text-4xl font-black">
          WELCOME BACK!
        </h1>

        <div className="mt-10 rounded-2xl border border-white/10 bg-[#101a2b] p-8">
          <h2 className="text-xl font-bold">Account Information</h2>

          <p className="mt-5 text-sm text-slate-400">Email address</p>
          <p className="mt-2 font-semibold">{email}</p>

          <p className="mt-6 text-sm text-emerald-400">
            Successfully authenticated.
          </p>
        </div>

        <div className="mt-8 rounded-2xl border border-white/10 bg-[#101a2b] p-8">
          <h2 className="text-xl font-bold">Minecraft Tools</h2>
          <p className="mt-3 text-slate-400">
            Log analysis, crash detection, and mod management are coming soon.
          </p>
        </div>
      </section>
    </main>
  );
}
