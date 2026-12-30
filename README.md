# Forex Calculator

A desktop calculator for forex traders, written in Java with Swing. It works out how big a position to open so that a losing trade costs only what you planned.

<img src=".github/screenshot.png" alt="The calculator showing a lot size of 0.20" width="380">

## What it does

- **Lot size** from your account balance, risk percentage and stop loss
- **Profit or loss** from a lot size and a number of pips
- Shows a message instead of failing when the input is not a number

## The maths

```text
risk amount = balance × risk %
lot size    = risk amount ÷ (stop loss in pips × 10)
profit      = lot size × pips × 10
```

For example, risking 1% of $10 000 with a 50-pip stop loss gives 0.20 lots.

It assumes a pip is worth $10 per standard lot, which holds for pairs quoted in US dollars such as EUR/USD. Other pairs need a different value.

## Run it

You need Java 11 or newer.

```bash
git clone https://github.com/Owentech-beep/ForexGUIApp.git
cd ForexGUIApp
java src/ForexGUIApp.java
```

## Ideas for later

Pip values per currency pair, live exchange rates and a trade journal.

Released under the MIT License. For learning only, not financial advice.

---

Built by **[Owen Makhuwila](https://github.com/Owentech-beep)** · [Portfolio](https://owentech-official-portfolio.vercel.app) · [LinkedIn](https://www.linkedin.com/in/owen-makhuwila-3772a5428/)
