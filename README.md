# Lend and Personal Ledger: feature prototype

A connected, clickable prototype of **Lend**, a payment intent for money you expect back, and the
**Personal Ledger** that tracks it. Built on a pixel-matched rebuild of the existing Split Expense
screens, using the reference screenshots as the source of truth.

*Design study only. Not affiliated with, or endorsed by, PhonePe. No real payments are made.*

Product reasoning (concept, information architecture, flows, edge cases): [`docs/personal-ledger.md`](docs/personal-ledger.md).

## Key rules
- **Pay**, **Split**, **Lend** and **Repayment** are separate intents. Pay never creates a loan.
- A loan is created **only** when a Lend payment succeeds. You can't add a loan by hand. Failed payments create nothing; pending ones wait for the bank.
- Records are keyed by transaction reference, so retries, refreshes and repeated confirmations can't create duplicates. A ledger that missed a payment resyncs from it.
- Repayments update one existing loan: through PhonePe (confirmed) or recorded by the lender for cash and other off-app payments ("Recorded by you"). They can't exceed what's left.
- Lent and Borrowed are never netted.

## Where it lives
Home → To Mobile Number → Send Money → **Personal Ledger** (a sibling of the existing Split
summary row) → Lent | Borrowed → person → loan. Lend is also offered next to Pay in the chat
composer once an amount is typed. Split Expenses (Groups | People) is unchanged.

## Use it
Tap the small tab on the right edge to open the prototype menu. From there you can jump to any
flow, set the **next payment result** (Success, Ledger delayed, Pending, Failed), replay a bank
confirmation, simulate someone lending you money or sending a reminder, reset the sample data,
or start as a new user.
URL shortcuts: `#ledger`, `#lend`, `#chat`, `#arun`, `#record`, `#priya`, `#notify`, `#remind-in`, `#history`, `#split`.

## Files
- `index.html`: the whole prototype (tokens, screens, router, ledger and payment simulation)
- `split.html`: the existing Split by Share / Amount / Percent screen, unchanged, opened from "Split New Expense"
- `docs/personal-ledger.md`: product and UX direction
- `assets/`: Inter (OFL) and an illustrated stand-in avatar; `vercel.json`: static hosting config
