# Case study notes: Collect, Build, Assemble

These are the working notes behind `case-study/index.html`: what evidence the case study uses, the raw decision log, how the five stories were chosen, what you still need to add, and both quality audits.

## 1. Collect: evidence used

| Source | Status | Used for |
|---|---|---|
| Your six ChatGPT share links | Read after you allowed chatgpt.com (images inside them weren't loaded) | 12 quotes, and correct credit for who proposed and who rejected each idea |
| Your briefs in the Claude session (Lend intent, no oldest-first, no manual loans, wording, hierarchy, pixel fidelity, and so on) | Read | Rules, the reasons behind them, and what was rejected |
| Git history of the prototype (41 commits, 17 Dec to 27 Dec 2026) | Read | Dates and what changed in each version |
| Past builds rendered from git | Rendered | Every "Before" and "Rejected" screen, and the iteration archive, is a real past build rather than a mock-up |
| Final prototype (build 29) | Rendered | The journey screens |
| Your Split Expense Summary screenshot | Measured | Type and spacing values in the UI system section |

### ChatGPT conversations (what each one contains)
| Share | Started | Contents used |
|---|---|---|
| …6eb4 "PhonePe User Flow" | 17 Dec, 11:43 | Your four starting ideas, including the lending question. The no-survey caveat. Your early choice "Adding transactions: both". ChatGPT's first IA (Split → Individual / People) |
| …f968 "PhonePe User Flow (1)" | 17 Dec, 16:19 | ChatGPT recommends the People section. Your "list is big, like 10 numbers" concern. "Separate by purpose, not by people". The payment-linked reframe. The critique ("a successful payment doesn't automatically mean a loan") and its reversal. The explanatory (not acknowledgement) notification. Oldest-first suggested as an allocation rule. Your "No, that can't be made" reply |
| …2f2e "PhonePe User Flow (2)" | 17 Dec, 17:20 | ChatGPT's "You're right… manual loan creation"; trust score 7 → 8.5. The Lend-intent brief sent to Claude ("Do not blindly assume… People tab") |
| …d39c "Review PhonePe UI Designs" | 19 Dec, 15:36 | Design review of the built screens. "Oldest is first" flagged. Your "there is no proper rule like the oldest loan must be repaid first" |
| …ca88 "Review PhonePe UI Designs (1)" | 19 Dec, 16:37 | Direction icons. Pay back total (raised by you). "Loan" sounds formal. Your critiques: pending, settled counts, affordance, "₹700 left" rows, transaction IDs, the Pay back control. ChatGPT advising against a bare "Repay" |
| …83ec "Review PhonePe UI Designs (2)" | Fri 25 Dec, 14:40 | The Lend copy: you rejected the "You're sending real money" suggestion |

### Credit, corrected after reading the conversations
- **Manual record creation and the People placement** were ChatGPT's early recommendations, and you initially chose "both" too. You reversed both decisions the same day.
- **Oldest-first** was suggested by ChatGPT, built by Claude, and rejected by you on 19 Dec.
- **Pay back total, the move away from "loan" wording, and most of Story 5** started with your critiques.
- **Accepted from ChatGPT:** "separate by purpose, not by people"; "Record repayment" naming; an explainer for first-time borrowers; "simplify visible statuses, not the underlying validation".

### How the journey images were made
- The prototype runs on one device as "you". Arun's phone and Kavya's phone were rendered as two separate sessions.
- For each one, the sample data for Arun and Kavya was cleared so the story reads cleanly. Three scenario chat messages from Kavya were added.
- Kavya's incoming Lend, and Arun receiving her repayment, were simulated with the prototype's own record logic.
- The case study says this in the journey intro.
- Scripts: `/tmp/claude-0/s/172010525517/scratchpad/cs_render.js` and `build_cs.py`. The scratchpad is temporary, so ask me to move them into the repo if you want to keep them.

## 2. Build: raw decision log (30)

| # | Decision | Level | Evidence (commit) |
|---|---|---|---|
| 1 | Lend is its own payment intent next to Pay, separate from Split | Strategic | 837ea39 |
| 2 | No manual creation of lending records | Strategic | 04e114d → 837ea39 |
| 3 | No retro-tagging old payments as loans ("Add to ledger") | Strategic | 04e114d → 837ea39 |
| 4 | Repay via PhonePe, or the lender records cash or other methods | Strategic | 837ea39 |
| 5 | A manual repayment updates a record and creates no transaction ("No money is sent or requested") | Tactical | ca0d474 |
| 6 | Reminders never change balances | Tactical | 837ea39 |
| 7 | To receive and To pay are never netted | Strategic | 04e114d onward |
| 8 | Personal Ledger is its own destination in Send Money, not inside Split → People | Strategic | 837ea39 |
| 9 | Split Expenses stays unchanged | Strategic | 837ea39 |
| 10 | Explicit record choice; no oldest-first rule | Strategic | 837ea39 ("Oldest is first") → ca0d474 |
| 11 | Skip the picker when there's one open record | Tactical | ca0d474 |
| 12 | Validation: empty, zero, non-numeric, more than what's left, more than ₹1,00,000 for Lend | Tactical | ca0d474 |
| 13 | Pay back total as one explicit payment; no partial "total" | Tactical | f575e30 |
| 14 | Plain wording: money records, To receive / To pay, Pay back (no "loan" or "debt") | Tactical | 39f8a8e, f575e30 |
| 15 | Payment state kept apart from ledger state; delayed sync says "no need to pay again"; one record per payment reference | Tactical | ca0d474 |
| 16 | Show only final outcomes; remove the Pending screen, the Awaiting card and Check status | Tactical | 7e71d9d, 0da4ea3, 8419deb |
| 17 | Lend copy no longer says "not a payment" | Micro | 692b137 |
| 18 | Prefill Pay back from the button tapped; editable; no autofocus | Micro | 1ed5ee5 |
| 19 | Hide "Full amount" at the full amount, with its space reserved | Micro | 1ed5ee5 |
| 20 | Red scope box changed to the Repayment tag's blue | Micro | 1ed5ee5 |
| 21 | Person page shows the total once; calculation bar removed | Tactical | 7c55387 |
| 22 | Money records rows are tappable, with a chevron | Micro | 7c55387 |
| 23 | Settled card removed from the ledger tabs | Micro | c43397f |
| 24 | Merged summary selector tried, then reverted | Tactical | f7f11e2 → cc40cae |
| 25 | Transaction IDs hidden from the UI, kept internally | Micro | da35b6b |
| 26 | "Left after" removed from history entries | Micro | b42a53e |
| 27 | "N amounts remaining" removed from contact rows | Micro | 939990f |
| 28 | Borrowed record: "₹X remaining" in neutral text, Repay on the right; original amount moved to details | Tactical | f3b7382 → e1b08cb |
| 29 | Ledger type scale matched to measured Split Expense Summary proportions | Micro | 58997ae → 1b6826b |
| 30 | Lend and Paid back shown as PhonePe-style card bubbles in chat | Micro | d917cbd |

### Shortlist logic
I kept decisions 1, 2, 8, 10 and the group 18–28. Each one has real alternatives, a stated trade-off and evidence in the repo.

The others are cut from the main narrative:
- **13 and 15:** good rules, but supporting detail. Story 4 mentions Pay back total.
- **16:** pending states. It appears in the overview archive and in "What's unresolved".
- **24:** the revert. It appears in the archive and the reflection.
- **29:** type scale. It's in the UI system section.

## 3. What you still need to provide

1. ~~ChatGPT excerpts~~: done, 12 quotes placed.
2. **Your name, email, LinkedIn and portfolio link** for the footer placeholder.
3. **Optional:** a screenshot of the real PhonePe Pay / Split entry points. Story 1 currently uses the prototype's Split screen, which reproduces PhonePe's.
4. **Optional:** a cover image or project thumbnail for your portfolio grid. The hero preview strip already works as one.
5. **Not available, so not claimed:** user interviews, usability tests and metrics. The case study states this up front.

## 4. Annotation guide (for porting to Figma, Framer or Notion)

- **Placement:** pins sit in the left margin, with a leader line and a dot on the element, so they never cover the interface.
- **Coordinates:** they come from the live DOM (`scratchpad/marks_journey.json`), as percentages of the screen.
- **Keep each note to what the screen can't say for itself**, i.e. the reason for the design. Example: "₹1,500 remaining refers to this record only, in normal dark text, because owing isn't an error". Don't write "Tap Repay to repay".

## 5. Quality audits

### 30-second scan
| Check | Result |
|---|---|
| Does the opening say what the project is? | ✓ The title names the product, the problem (lending and repayment) and the idea (same ₹1,000, different promise) |
| Is the solution visible early? | ✓ Four final screens sit above the fold, plus the prototype button |
| Do the headings create curiosity? | ✓ e.g. "Why I rejected oldest-first repayment", "One row, five versions" |
| Are there annotated screens? | ✓ 8 annotated screens in the journey, and labelled before/after pairs |
| Does it avoid a generic template? | ✓ No Research / Ideation / Wireframes headings; it's ordered by decisions |

### 10-minute scrutiny
| Check | Result | Note |
|---|---|---|
| Specific, grounded problem | ✓ | Three ₹1,000 scenarios; no invented research |
| Alternatives and trade-offs | ✓ | Tables in Stories 1, 2 and 4; IA options in Story 3 |
| Each story reveals reasoning | ✓ | Every story has a Turning point block |
| The archive explains rejections | ✓ | Each version has a "what was wrong" line |
| My decisions vs AI execution | ✓ | "Who did what" section and dated quotes, labelled "Me" or "ChatGPT"; accepted and rejected AI proposals are both named |
| Claims honest and supported | ✓, with caveats | Value framed as hypotheses; the open issue (calculation bar on Pay back) left visible; simulated sides of the journey disclosed; the reason for the revert isn't invented |

**Fixed during the audit:**
- Corrected dates: the oldest-first picker was 17 Dec, not 19 Dec; the revert came the next day, not the same day.
- Relabelled scenario quotes as "Likely concern" so they don't read as research quotes.
- Captioned the cash-repayment screen as shown on another record.
