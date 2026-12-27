# Personal Ledger and Lend: product and UX direction

Design study for an internal feature concept. Not affiliated with, or endorsed by, PhonePe.

## 1. The concept

People lend money over UPI all the time, but a UPI transfer doesn't say *why* the money moved.
A few weeks later neither side remembers whether ₹1,000 was a gift, a share of dinner or a loan,
or how much is still owed. Personal Ledger fixes this by giving lending its **own payment intent**.

| Intent | What the user means | What it creates |
|---|---|---|
| **Pay** | "Here's money." Gifts, transfers, shopping, dinner. | A payment. **Never** a loan, whoever the recipient is. |
| **Split** | "We shared a cost." | Existing Split Expenses balances (groups and people). Unchanged. |
| **Lend** | "I'm lending you this and expect it back." | A payment **and**, only once it succeeds, a loan record for both people. |
| **Repayment** | "This pays back a specific loan." | An update to an existing loan. Never a new loan. |

The rules that follow from this:
- A loan exists only because a **Lend payment succeeded**. There is no "add a loan" form, so nobody can claim they lent money they didn't send.
- Failed payments create nothing. Only final outcomes (successful or failed) are shown. A payment the bank hasn't confirmed yet stays internal: not shown anywhere, not counted.
- Each loan is created from its transaction reference, so a refresh or a repeated bank callback can't create a second copy. If the ledger missed a successful payment, it resyncs from that reference the next time it opens.
- Repayments always belong to one loan. They can come through PhonePe (confirmed by PhonePe) or be recorded by the lender for cash and other off-app payments (marked "Recorded by you", never shown as a PhonePe payment).
- **Lent and Borrowed are never netted.** If you owe Arun ₹1,000 and Arun owes you ₹500, both amounts show separately.

## 2. Where it lives (information architecture)

**Recommendation: a separate destination, Personal Ledger, next to Split summary on the Send Money screen. It does not go inside the Split Expenses People tab.**

What exists today (from the screenshots):
- Home → *To Mobile Number* → **Send Money** → *Split summary* row → **Split Expense Summary** with **Groups | People** tabs.
- In Split Expenses, **People** means "people I share expenses with", and its balances come from group splits ("Settle ₹3", *Mark ₹3 as received*).

Why not the People tab:
- **Same word, two meanings.** "Arun: Settle ₹3" (a share of a dinner) and "Arun owes you ₹1,000" (a loan) would sit side by side. They're settled differently: a split is settled per group, a loan is repaid per loan. Mixing them invites people to net them in their head, which is exactly what the product must not do.
- **Splits are symmetric, loans aren't.** A split balance is one net number per person. A loan is directional with its own history, so lent and borrowed need separate views.
- **Split Expenses would get a third meaning.** It's about shared costs. Lending isn't a shared cost.

Why next to Split summary:
- Send Money is already the home of person-to-person money in PhonePe. It's where users go to pay a person, and it already hosts the Split summary row, so a "Personal Ledger" row right below it follows an existing pattern and adds **no new navigation layer**.
- The two rows read as siblings: *Split summary* for shared costs, *Personal Ledger* for money lent and borrowed. Each opens its own summary screen built from the same components (balance header, two tabs, list cards, one primary action).

Inside Personal Ledger: a balance header with **two separate figures** (Lent outstanding | Borrowed outstanding), then **Lent | Borrowed** tabs styled like Groups | People. Each tab is person-wise; a person opens to their individual loans; a loan opens to its full history.

Where people *do* the lending (intent at the point of payment):
- **Chat composer:** when an amount is typed, the composer offers **Pay** and **Lend** side by side. Same place as Pay, so the choice is explicit and costs one tap.
- **Personal Ledger → LEND MONEY** (pick a person, enter an amount).
- **A person's ledger → Lend** chip, to lend again.

Where it shows up afterwards: chat bubbles (marked LENT, LENT TO YOU or REPAID), History (with Lend and Repayment tags) and transaction details (with a link to the loan). Alerts are where borrowers find out they've been lent money, and see reminders and repayments the lender recorded.

The Split Expense Summary, including its People tab, is unchanged.

## 3. Flows

1. **Discover and access.** Send Money → *Personal Ledger* row (shows "Lent ₹X · Borrowed ₹Y"). The chat composer offers *Lend* next to *Pay*. The empty ledger explains Lend in one sentence and offers LEND MONEY.
2. **Lend.** Choose a person → Lend screen (amount, optional note, a line saying the person will see this as a loan) → choose bank account → processing → result.
   - *Success:* "Payment Successful" with a **Lend** tag, then "Added to Personal Ledger · View loan".
   - *Success, ledger delayed:* "Updating your Personal Ledger…" until it resyncs by transaction reference.
   - *Bank slow:* no "Payment Pending" screen. The user stays on "Processing payment" until the bank answers, then sees Payment Successful or Payment Failed.
   - *Failed:* "Payment Failed. No loan was recorded." Retry starts a new attempt.
3. **Borrower is notified.** The alert reads "Meera Nair lent you ₹1,500. Recorded as borrowed money in your Personal Ledger. Repay anytime, in parts or in full." It opens the loan, with a one-time explainer of what Lend means.
4. **View borrowed money.** Borrowed tab → person → loans → loan history.
5. **Repay (borrower).** From a loan, choose Repay (or from the person, picking the loan if there's more than one). The repay screen shows the loan, Borrowed − Repaid = Outstanding, the amount (or *Full amount*), and the balance after repayment as you type. Empty, zero, negative, non-numeric and too-large amounts get inline messages. The confirmation names the loan, the account and the balance after. A successful repayment updates only that loan, for both people.
6. **Record an external repayment (lender).** Loan → *Record repayment* → amount, method (Cash / Other UPI app / Bank transfer), date, note → a confirmation showing the loan, outstanding, amount received and outstanding after, with "No money is sent or requested". It updates the loan record only (no payment transaction), is marked "Recorded by you · Cash", and the borrower is notified.
7. **Remind.** Person or loan → *Send reminder* → preview of the message with the outstanding amount → Send. The borrower gets one notification that opens their loans and shows the current balance, never a stale one. In chat, the reminder card shows the current status ("Now ₹X outstanding" or "Repaid since") and links to the loan. A reminder never starts a payment. One reminder per person per day.
8. **History.** Each loan shows its original amount and date, then every repayment in order with the running balance and its source (PhonePe-confirmed, recorded by you, or recorded by the lender). History and chat label every transaction as Pay, Lend or Repayment.

## 4. Wording and long lists

- Inside Personal Ledger, balances read **To receive** (money you lent) and **To pay** (money you borrowed). The tabs stay **Lent** and **Borrowed**. Split Expenses keeps PhonePe's own "You get back" and "You need to pay".
- The summary shows the two totals side by side in equal columns, never netted.
- Each tab has a search box (name, or 3+ digits of a phone number) and a sort (Recent, Highest amount). Rows are compact contact rows: name first, open loans and last activity below, the amount on the right. Settled people sit in a collapsed "Settled" card, expanded by tapping View, and appear in search results.
- A payment that was still processing when the app closed is kept internally as pending and not shown or counted. When the bank answers, it resolves in the background and a toast reports the outcome.

## 5. Friendly wording and paying back the total

- User-facing text avoids "loan": records are **money records**, the detail screen is **Payment details**, actions are **Pay back** / **Repay**, and balances are **remaining** (To receive / To pay). Code and data keep their internal names.
- When you owe one person several amounts, their page shows **Pay back total ₹X** (one payment that settles every listed amount) and, on each amount, **Repay** (that amount only, in part or in full). With one amount left, the button reads **Pay back ₹X**.
- A total payment is one PhonePe transaction carrying the exact list of amounts it settles. Its confirmation lists each amount, the total, and "₹0 · all settled". All amounts are re-checked before paying; if any changed, the user is asked to review the new total. After success, each listed amount gets its own repayment entry with the same reference, so nothing is duplicated. Partial total payments are not offered, so nothing is ever allocated implicitly.

### Person page: one summary, then the records

- The person's overall amount ("To receive from Arun ₹1,000" / "To pay Priya ₹2,000") is shown once, in the top card. The card holds no breakdown (no Lent − Repaid = Remaining bar, no "N amounts remaining" note); on the To pay side it also carries the one person-level action, **Pay back total**.
- **Money records** follows directly as a plain heading (no subtitle, no card) and lists each record in PhonePe's Split History row: date tile, purpose, then the record's own figures: "₹500 lent", or "₹500 of ₹1,000 repaid" when part is paid. On the right is that record's **Remaining ₹X** in green or red, or a grey **Settled**.
- The whole row is tappable (with a chevron, Enter/Space works too) and opens Payment details. **Repay** inside a To pay row is a separate tap target and opens repayment for that record only.
- Borrowed records in the list show only the name and "₹X remaining" (neutral colour), with **Repay** on the right; the original amount and history live on Payment details. Fully repaid records read "Fully repaid" and have no button.
- Settled records stay in the list. The header total always equals the sum of the records' remaining amounts.

## 6. Edge cases and decisions

| Case | Behaviour |
|---|---|
| Payment succeeds, ledger lags | The result screen shows "Updating…". The ledger resyncs from successful transactions without records every time it opens. |
| Payment pending | Never shown: no Pending screen, label, card or manual check. Not counted. Becomes a money record only when it succeeds. |
| Payment fails | No record is created. Retry makes a new attempt with a new reference. |
| Double tap / repeated confirmation | The pay button locks on first tap. Records are keyed by transaction reference, so replaying a confirmation creates nothing new. |
| Repayment larger than what's left | Blocked inline ("Can't be more than the ₹500 left on this loan"). |
| Several open loans with one person | There is no oldest-first rule. The user explicitly picks the loan; each option shows its description, original amount, amount repaid and outstanding. The chosen loan is carried into the repay screen and the confirmation, and only that loan is updated. With one open loan the picker is skipped. If the loan is settled or changes before payment, the user is asked to check the amount or pick again. |
| Both directions with one person | Two separate balances in two tabs, each linking to the other. Never netted. |
| Cash repayment | Recorded by the lender against one loan and labelled as recorded, not PhonePe-confirmed. The borrower is notified and can message the lender if it's wrong. |
| Borrower doesn't understand Lend | Notification copy explains it, plus a one-time explainer on first open. |
| Lender and borrower disagree | Both views come from the same loan and repayment records. Manually recorded entries are labelled with who recorded them. |
| Settled loan | Stays in history with "Settled on <date>". People with nothing left move to a collapsible *Settled* list. |

Deliberately left out: due dates, scheduled reminders, interest, net balances, and manually created loans.
