# Personal Ledger — feature prototype

A connected, clickable prototype of a **Personal Ledger** inside Split Expenses: track money you
**lent** (you get back) and money you **borrowed** (you need to pay), per person, with separate
balances that never offset each other. Built on top of a pixel-matched rebuild of the existing
Split Expense screens, using the reference screenshots as the source of truth.

*Design study only. Not affiliated with, or endorsed by, PhonePe. No real payments are made.*

## Where it lives
Home → To Mobile Number → Send Money → **Split summary** → Split Expense Summary → **People** tab.
The existing Groups tab, group detail, Settle Expenses and the people-with-split-balances list are
kept as they are. The ledger sits below them in the People tab.

Other entry points:
- **History tab** → a payment → *Add to Ledger*
- **Chat** → a payment bubble → *Add to ledger*, or a tag showing it's already in the ledger
- **Payment Successful** → *Add to Ledger* (or *Record repayment* if you owe that person)
- **Alerts** → a payment request → *Add to Borrowed Ledger* (optional, needs explicit confirmation)

## Rules it follows
- Lent and Borrowed are separate per person: balance = entries − repayments in that direction.
- Repayments are separate history entries; nothing is overwritten or deleted. Full settlement shows
  "Settled" and keeps the history. Repayments can't exceed the outstanding amount.
- Payments and requests are only added when you classify them, and only once (duplicates blocked).
- Unsaved Add Transaction and repayment drafts survive going back.

## Use it
Tap the small tab on the right edge for the prototype menu: jump to any flow, reset sample data,
or start as a new user (empty state). Sample data: Arun (lent ₹1,500, repaid ₹500), Priya
(borrowed ₹3,000, repaid ₹1,000), Karthik (lent ₹2,000 and borrowed ₹500), Divya (all settled).
URL: `#entry`, `#add`, `#arun`, `#repay`, `#karthik`, `#divya`, `#history`, `#chat`, `#success`,
`#request`, `#split`; `?font=inter|system`.

## Files
- `index.html`: the whole prototype (tokens, screens, router, ledger logic)
- `split.html`: the existing Split by Share / Amount / Percent screen, unchanged, embedded from "Split New Expense"
- `assets/fonts/`: Inter (OFL); `assets/img/avatar-unkillll.svg`: illustrated stand-in avatar
- `vercel.json`: static hosting config
