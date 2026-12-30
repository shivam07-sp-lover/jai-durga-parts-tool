# Reflection

## What I got wrong at the start
When I first thought about building an inventory tool for Jai Durga Electricals & Electronics, I assumed Sanjay ji needed something fancy—like a billing screen, barcode scanning, or a mobile app with daily sales tracking. After actually spending time at the shop, I realized how wrong that was. He works alone at a busy repair counter with tools in his hands, so typing every ₹15–₹30 part into an app would just slow him down. His real problem wasn't daily billing; it was simply forgetting which small spare parts were about to run out before a wholesale market trip.

## What I would cut or simplify
If I rebuilt this again, I would make it even simpler. Right now `data.csv` has 9 columns including `last_restocked_days_ago` and `notes`, which are useful for reference but not actually used in the reorder math. Dropping the extra columns and sticking to just part name, unit cost, current stock, minimum required, and weekly usage would make updating the file much faster for a shop owner.

## Where AI helped and where it wasted time
AI was genuinely helpful for structuring the Java CLI code, formatting the console table cleanly, and adding proper bad-row checks so the program doesn't crash on a typo in `data.csv`. It also helped me troubleshoot Git and PowerShell errors quickly.

Where it wasted time was over-complicating simple steps—for example, putting a `custom_data.csv` example in the README that wasn't actually there, or giving placeholder URLs that tripped me up during GitHub push. Keeping things simple and checking each step directly in the terminal worked much better.