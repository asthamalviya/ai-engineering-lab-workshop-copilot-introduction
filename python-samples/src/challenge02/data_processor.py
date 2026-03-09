"""
Sample: Cryptic legacy code

Ask Copilot:
1. What does this do?
2. What do these names mean?
3. What edge cases break this?
4. How to refactor for clarity?
"""


def proc_data(recs, cfg):
    """Process records according to configuration"""
    res = []
    for r in recs:
        if r.get('t') == 'A' and r.get('s') > cfg['thr']:
            v = r['v'] * cfg['mult']
            if cfg.get('adj'):
                v = v * (1 + r.get('adj_f', 0))
            res.append({'id': r['id'], 'val': v, 'proc': True})
        elif r.get('t') == 'B':
            res.append({'id': r['id'], 'val': r['v'], 'proc': False})
    return res


def main():
    """Example usage"""
    records = [
        {'id': 1, 't': 'A', 's': 100, 'v': 50, 'adj_f': 0.1},
        {'id': 2, 't': 'B', 's': 50, 'v': 25},
        {'id': 3, 't': 'A', 's': 200, 'v': 75},
    ]
    
    config = {'thr': 75, 'mult': 1.5, 'adj': True}
    
    result = proc_data(records, config)
    print(f"Processed {len(result)} records")
    for item in result:
        print(f"  ID {item['id']}: val={item['val']}, processed={item['proc']}")


if __name__ == "__main__":
    main()
