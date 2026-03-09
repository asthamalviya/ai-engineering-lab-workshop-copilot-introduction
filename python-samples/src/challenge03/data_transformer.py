"""
Sample: Long function doing too much

Challenge: Break into focused functions, improve names
"""


def transform_and_analyse_data(data, config):
    """
    Process data according to configuration.
    
    Args:
        data: List of dictionaries with 'value' and optional 'id' keys
        config: Configuration with 'threshold' and 'multiplier' keys
    
    Returns:
        Dictionary with transformed data and statistics
    """
    threshold = config.get('threshold', 0)
    multiplier = config.get('multiplier', 1.0)
    
    if not data or not isinstance(data, list):
        return {'error': 'Invalid data'}
    
    transformed = []
    total = 0
    count = 0
    
    for item in data:
        if not isinstance(item, dict) or 'value' not in item:
            continue
        
        value = item['value']
        if value < threshold:
            continue
        
        new_value = value * multiplier
        total += new_value
        count += 1
        
        transformed.append({
            'id': item.get('id', 'unknown'),
            'value': new_value
        })
    
    return {
        'data': transformed,
        'stats': {
            'total': total,
            'count': count,
            'average': total / count if count > 0 else 0
        }
    }


def main():
    """Example usage"""
    data = [
        {'id': 'item1', 'value': 100},
        {'id': 'item2', 'value': 50},
        {'id': 'item3', 'value': 200},
        {'id': 'item4', 'value': 75},
    ]
    
    config = {
        'threshold': 60,
        'multiplier': 1.5
    }
    
    result = transform_and_analyse_data(data, config)
    print(f"Transformed {result['stats']['count']} items")
    print(f"Total: {result['stats']['total']:.2f}")
    print(f"Average: {result['stats']['average']:.2f}")
    print("\nData:")
    for item in result['data']:
        print(f"  {item['id']}: {item['value']:.2f}")


if __name__ == "__main__":
    main()
