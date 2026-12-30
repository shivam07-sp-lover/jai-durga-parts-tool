# Jai Durga Electricals & Electronics — Spare Parts Reorder Tool

A simple offline Java CLI tool built for **Sanjay Dhiryan** (Owner & Technician, *Jai Durga Electricals & Electronics*, Sale & Service) to turn weekly shelf counts into a clear wholesale reorder list and budget.

## Problem
Sanjay ji stocks dozens of small repair spare parts (capacitors, bulbs, switches, thermostats, holders, wires) without any written inventory log. Running on memory leads to two issues:
- Fast-moving repair parts occasionally run out mid-repair and delay customer jobs.
- Slow-moving items sometimes get over-ordered during wholesale trips, tying up cash.

## How It Works
`PartsReorderTool.java` reads `data.csv` and applies two simple rules:
- `target_stock = max(min_required, weekly_used * BUFFER_WEEKS)` (default `BUFFER_WEEKS = 2`)
- `order_qty = max(0, target_stock - current_stock)`
- Items with `current_stock <= CRITICAL_STOCK_LIMIT` (`<= 2`) are flagged as **CRITICAL**; items with `order_qty > 0` are flagged as **REORDER**; otherwise **OK**.
- Bad rows (missing columns, invalid numbers, or negative values) are skipped with a clear `[WARNING]` message instead of crashing.

## How to Run
```bash
javac PartsReorderTool.java
java PartsReorderTool

=== JAI DURGA ELECTRICALS - PARTS REORDER REPORT ===
Buffer Weeks: 2 | Critical Limit: <= 2
--------------------------------------------------------------------------------
ID    Part Name                    Stock    Order    Est.Cost   Status     Notes
--------------------------------------------------------------------------------
P01   Ceiling Fan Capacitor 2.5mfd 3        13       Rs.325     REORDER    Fast moving in repair
P02   LED Bulb 9W B22              14       0        Rs.0       OK         Steady walk-in sale
P03   Iron Thermostat Plate        1        5        Rs.300     CRITICAL   Urgent shortage
--------------------------------------------------------------------------------
Total Valid Parts Checked : 3
Skipped Bad Rows          : 0
CRITICAL Parts (Urgent)   : 1
REORDER Parts             : 1
Estimated Wholesale Budget: Rs. 625.00
================================================================================